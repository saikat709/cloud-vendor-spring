package com.vendor.cloud.api.model;

import com.vendor.cloud.api.constants.ProductTarget;
import com.vendor.cloud.api.constants.ProductType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    @NotNull
    String name;

    String description;

    @NotNull
    ProductType type;

    @NotNull
    ProductTarget target;

    @NotNull
    Integer price;

    Integer discount;
}
