package com.roman251362.jewelry_workshop.model.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "id_product", nullable = false)
    private Integer id;

    @Column(name = "product_type", length = 50)
    private String productType;

    @Column(name = "product_weight", precision = 7, scale = 3)
    private BigDecimal productWeight;

}