package com.roman251362.jewelry_workshop.model.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "id_customer", nullable = false)
    private Integer id;

    @Column(name = "customer_name", length = 100)
    private String customerName;

}