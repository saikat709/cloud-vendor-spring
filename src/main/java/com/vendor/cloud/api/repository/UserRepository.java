package com.vendor.cloud.api.repository;

import com.vendor.cloud.api.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository  extends CrudRepository<User, UUID> {

    public Optional<User> findByEmail(String email);

}
