package com.vendor.cloud.api.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Sell {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    Integer paymentId;

    Integer price;

    @OneToMany
    Product[] products;

    @OneToOne
    Coupon coupon;
}
