package com.app.ecom.Controller;


import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @GetMapping("getCart")
    public ResponseEntity<List<CartItem>> getAllCartItems(@RequestHeader("X-User-ID") String userId){
        return cartService.getCartItems(userId).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }


    @PostMapping("addToCart")
    public ResponseEntity<Void> addToCart(@RequestHeader("X-User-ID") String userId, @RequestBody CartItemRequest request){
        boolean result = cartService.addToCart(userId,request);
        return result ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart(@RequestHeader("X-User-ID") String userId,@PathVariable Long productId){
        boolean result = cartService.deleteItemFromCart(userId,productId);
        return result ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
