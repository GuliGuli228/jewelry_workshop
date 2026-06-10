package com.roman251362.jewelry_workshop.model.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "material")
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "id_material", nullable = false)
    private Integer id;

    @Column(name = "material_name", length = 50)
    private String materialName;

    @Column(name = "price_per_gramm_rub", precision = 12, scale = 2)
    private BigDecimal pricePerGrammRub;

}