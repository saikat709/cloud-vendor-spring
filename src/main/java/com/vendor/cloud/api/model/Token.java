package com.vendor.cloud.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.CreatedDate;

import java.util.Date;
import java.util.UUID;

@Entity
public class Token {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    @NotNull
    public String accessToken;

    @NotNull
    public String refreshToken;

    @ManyToOne
    User generatedBy;

    @CreatedDate
    Date createdOn;

    public UUID getId() {
        return id;
    }


    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public User getGeneratedBy() {
        return generatedBy;
    }

    public void setGeneratedBy(User generatedBy) {
        this.generatedBy = generatedBy;
    }

    public Date getCreatedOn() {
        return createdOn;
    }
}
