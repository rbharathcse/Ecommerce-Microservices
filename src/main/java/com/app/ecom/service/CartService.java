package com.app.ecom.service;

import com.app.ecom.Repository.CartItemRepository;
import com.app.ecom.Repository.ProductRepository;
import com.app.ecom.Repository.UserRepository;
import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.model.Product;
import com.app.ecom.model.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Optional<List<CartItem>> getCartItems(String userId){
        return userRepository.findById(Long.valueOf(userId))
                .map(cartItemRepository::findByUser);
    }


    public boolean addToCart(String userId, CartItemRequest request) {
        if (userId == null || userId.isBlank() || request == null) {
            return false;
        }

        if (request.getProductId() == null || request.getQuantity() == null || request.getQuantity() <= 0) {
            return false;
        }


        Optional<Product> productOpt = productRepository.findById(request.getProductId());
        if (productOpt.isEmpty()) {
            return false;
        }

        Product product = productOpt.get();

        if (product.getStockQuantity() < request.getQuantity()) {
            return false;
        }

        Optional<User> user = userRepository.findById(Long.valueOf(userId));
        if (user.isEmpty()) {
            return false;
        }

        User user1 = user.get();

        CartItem existingCartItem = cartItemRepository.findByUserAndProduct(user1, product);

        if (existingCartItem != null) {
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setUser(user1);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItemRepository.save(cartItem);
        }

        return true;
    }

    public boolean deleteItemFromCart(String userId, Long productId) {


        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<User> user = userRepository.findById(Long.valueOf(userId));
        if(productOpt.isPresent() && user.isPresent()){
            cartItemRepository.deleteByUserAndProduct(user.get(),productOpt.get());
            return true;
        }


        return false;
    }

    public void clearCart(String userId) {
        Optional<User> user = userRepository.findById(Long.valueOf(userId));
        user.ifPresent(cartItemRepository::deleteByUser);

    }
}