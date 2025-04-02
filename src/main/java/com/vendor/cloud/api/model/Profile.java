package com.vendor.cloud.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID   id;

    String bio;

    String country;

    String city;

    String address;

    String photoUrl;

    String phone;

    String portfolio;

    String socialMediaProfile;
}
