package com.ecom.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;
    private String image;
    private String description;
    private Integer quantity;
    private double price;
    private double discount;
    private double specialPrice;

    // 🔹 Relationship with Category
    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryEntity category;

    // 🔹 Relationship with User (✅ add this)
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "cartitem_id")
    private CartEntity cartentity;

    @OneToMany(mappedBy = "product" , cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    private List<CartItem> cartitems;

}
