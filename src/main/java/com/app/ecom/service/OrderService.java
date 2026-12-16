package com.app.ecom.service;

import com.app.ecom.Repository.OrderRepository;
import com.app.ecom.Repository.UserRepository;
import com.app.ecom.dto.OrderItemResponse;
import com.app.ecom.dto.OrderResponse;
import com.app.ecom.enums.OrderStatus;
import com.app.ecom.model.CartItem;
import com.app.ecom.model.Order;
import com.app.ecom.model.OrderItem;
import com.app.ecom.model.User;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Optional<OrderResponse> placeOrder(String userId) {
        Optional<List<CartItem>> cartItems = cartService.getCartItems(userId);
        if(cartItems.isEmpty()){
            return Optional.empty();
        }

        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        if(userOpt.isEmpty()){
            return Optional.empty();
        }

        User user = userOpt.get();

        BigDecimal totalPrice = cartItems.stream().map(cartItems1 -> cartItems1.getFirst().getPrice()).reduce(BigDecimal.ZERO,BigDecimal::add);

        Order order = new Order();

        order.setUser(user);
        order.setOrderStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);
        List<OrderItem> orderItems = cartItems.stream().map(cartItem -> new OrderItem(
                null,
                cartItem.getFirst().getProduct(),
                cartItem.getFirst().getQuantity(),
                cartItem.getFirst().getPrice(),
                order

        )).toList();

        order.setOrderItemList(orderItems);
        Order savedOrder = orderRepository.save(order);

        cartService.clearCart(userId);


        return Optional.of(mapToOrderResponse(savedOrder));
    }

    private OrderResponse mapToOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getOrderStatus(),
                order.getOrderItemList().stream().map(
                        item ->   new OrderItemResponse(
                                item.getId(),
                                item.getProduct().getId(),
                                item.getQuantity(),
                                item.getPrice(),
                                item.getPrice().multiply(new BigDecimal(item.getQuantity()))
                        )).toList()
                );

    }
}

