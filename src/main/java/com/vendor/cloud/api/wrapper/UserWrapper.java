package com.vendor.cloud.api.wrapper;

import com.vendor.cloud.api.dto.RegisterRequestDto;
import com.vendor.cloud.api.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserWrapper {

    public User dtoToModel(RegisterRequestDto requestDto){
        User user = new User();
        user.setName(requestDto.getName());
        user.setEmail(requestDto.getEmail());
        user.setGender(requestDto.getGender());
        user.setAge(requestDto.getAge());
        user.setPassword(requestDto.getPassword());
        if ( user.getType() != null ){
            user.setType(requestDto.getType());
        }
        return user;
    }
}
