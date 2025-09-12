package com.moonstack.service;

import com.moonstack.dtos.request.ChangePasswordRequest;
import com.moonstack.dtos.request.RegisterRequest;
import com.moonstack.dtos.request.UserRequest;
import com.moonstack.dtos.request.UserUpdateRequest;
import com.moonstack.dtos.response.UserResponse;
import com.moonstack.entity.User;
import com.moonstack.response.PageResponse;

public interface UserService
{
    UserResponse add(UserRequest request);

    UserResponse getById(String id);

    PageResponse<UserResponse> getAll(Integer page,Integer size);

    UserResponse update(String id, UserUpdateRequest updateRequest);

    UserResponse userActiveInactive(String id);

    String delete(String id);

   // String changePassword(String id, ChangePasswordRequest request);

    Boolean validateUser(String email);

    User loadUserByUsername(String email);

    User findById(String id);

    // after
    void register(RegisterRequest request);
}
