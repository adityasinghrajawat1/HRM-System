package com.moonstack.service;

import com.moonstack.dtos.request.AuthRequest;
import com.moonstack.dtos.request.RefreshTokenRequest;
import com.moonstack.dtos.response.AuthResponse;
import com.moonstack.entity.User;

public interface AuthService
{
//    String login(int count);
//    String logout(int count);

    AuthResponse login(AuthRequest authRequest);
    AuthResponse refreshToken(RefreshTokenRequest request);

    String logout(String userId);
    //String login(User user);

}
