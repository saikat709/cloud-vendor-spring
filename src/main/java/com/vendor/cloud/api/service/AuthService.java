package com.vendor.cloud.api.service;

import com.vendor.cloud.api.constants.TokenType;
import com.vendor.cloud.api.dto.TokenRequestDto;
import com.vendor.cloud.api.dto.TokenResponseDto;
import com.vendor.cloud.api.model.Token;
import com.vendor.cloud.api.repository.TokenRepository;
import com.vendor.cloud.api.repository.UserRepository;
import com.vendor.cloud.api.utils.JwtTokenUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final TokenRepository tokenRepository;
    private final JwtTokenUtil jwtTokenUtil;
    private final UserRepository userRepository;

    public AuthService(TokenRepository tokenRepository, JwtTokenUtil jwtTokenUtil, UserRepository userRepository){
        this.tokenRepository = tokenRepository;
        this.jwtTokenUtil = jwtTokenUtil;
        this.userRepository = userRepository;
    }

    public TokenResponseDto getToken(TokenRequestDto tokenRequestDto){
        TokenResponseDto res = new TokenResponseDto();
        Token newToken = new Token();

        newToken.setAccessToken(jwtTokenUtil.getJwtToken( TokenType.ACCESS,  tokenRequestDto.getEmail()));
        newToken.setRefreshToken(jwtTokenUtil.getJwtToken(TokenType.REFRESH, tokenRequestDto.getEmail()));
        newToken.setGeneratedBy(userRepository.findByEmail(tokenRequestDto.getEmail()).orElseThrow());
        tokenRepository.save(newToken);

        res.setAccessToken(newToken.getAccessToken());
        res.setRefreshToken(newToken.getRefreshToken());

        return res;
    }
}