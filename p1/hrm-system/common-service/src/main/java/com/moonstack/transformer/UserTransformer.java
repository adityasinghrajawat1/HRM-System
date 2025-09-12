package com.moonstack.transformer;

import com.moonstack.dtos.request.UserRequest;
import com.moonstack.dtos.response.UserResponse;
import com.moonstack.entity.User;
import com.moonstack.utils.Helper;

public class UserTransformer
{
    public static User convertUserRequestToUser(UserRequest request)
    {
        User user = User.builder()
                .id(Helper.generateId())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .isActive(true)
                .deleted(false)
                .build();
        return user;
    }

    public static UserResponse convertUserToUserResponse(User user)
    {
        UserResponse response = UserResponse.builder()
                .id(user.getId())
                //.firstName(user.getFirstName())
                //.lastName(user.getLastName())
                .email(user.getEmail())
                //.acc_type(user.getAcc_type())
               // .active(user.getIsActive())
                .build();
        return response;
    }
}
