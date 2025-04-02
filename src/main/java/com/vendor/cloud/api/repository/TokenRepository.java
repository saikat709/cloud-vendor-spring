package com.vendor.cloud.api.repository;


import com.vendor.cloud.api.model.Token;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TokenRepository extends CrudRepository<Token, UUID> {  }
