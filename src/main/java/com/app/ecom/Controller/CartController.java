package com.app.ecom.Controller;


import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("addToCart")
    public ResponseEntity<Void> addToCart(@RequestHeader("X-User-ID") String userId, @RequestBody CartItemRequest request){
        boolean result = cartService.addToCart(userId,request);
        System.out.println("Result" + result);
        return result ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }
}
