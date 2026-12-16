package com.app.ecom.Repository;


import com.app.ecom.model.CartItem;
import com.app.ecom.model.Product;
import com.app.ecom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    void deleteByUser(User user);

    CartItem findByUserAndProduct(User user, Product product);

    void deleteByUserAndProduct(User user1, Product product);

    List<CartItem> findByUser(User user);
}
