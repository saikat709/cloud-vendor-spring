package com.vendor.cloud.api.model;

import com.vendor.cloud.api.constants.Gender;
import com.vendor.cloud.api.constants.UserType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull
    String name;

    @Email
    @NotNull
    String email;

    @NotNull
    String password;

    @NotNull
    Integer age;
    @NotNull
    Gender gender;

    @NotNull
    UserType type;

    @OneToMany
    Product[] products;

    public User(String name, String email, Integer age, Gender gender) {
        this.email = email;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.type = UserType.CUSTOMER;
    }

    public User() {

    }

    public String getName() { return name; }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
