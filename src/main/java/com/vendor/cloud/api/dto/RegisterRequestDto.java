package com.vendor.cloud.api.dto;

import com.vendor.cloud.api.constants.Gender;
import com.vendor.cloud.api.constants.UserType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class RegisterRequestDto {
    @NotBlank
    String name;

    @NotBlank
    @Email
    String email;

    @NotBlank
    String password;

    @NotBlank(message = "You must provide your age.")
    @Min(value = 10, message = "You age must be at least 10 to register")
    int age;

    @NotBlank @Enumerated(EnumType.STRING)
    Gender gender;
    UserType type;

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }
}
