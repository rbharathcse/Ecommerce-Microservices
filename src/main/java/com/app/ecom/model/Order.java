package com.app.ecom.model;


import com.app.ecom.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "orders")
@Data
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    private BigDecimal totalAmount;
    private OrderStatus orderStatus = OrderStatus.PENDING;

    @OneToMany(orphanRemoval = true,cascade = CascadeType.ALL ,mappedBy = "order" )
    private List<OrderItem> orderItemList = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
