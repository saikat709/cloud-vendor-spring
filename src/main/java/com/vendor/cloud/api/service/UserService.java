package com.vendor.cloud.api.service;

import com.vendor.cloud.api.dto.RegisterRequestDto;
import com.vendor.cloud.api.model.User;
import com.vendor.cloud.api.repository.UserRepository;
import com.vendor.cloud.api.wrapper.UserWrapper;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final UserWrapper userWrapper;

    public UserService( UserRepository userRepo, UserWrapper userWrapper ){
        this.userWrapper = userWrapper;
        this.userRepo = userRepo;
    }

    public User registerUser(RegisterRequestDto registerRequestDto){
        return userRepo.save(userWrapper.dtoToModel(registerRequestDto));
    }
}
