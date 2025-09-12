package com.moonstack.controller;

import com.moonstack.constants.Message;
import com.moonstack.dtos.request.ChangePasswordRequest;
import com.moonstack.dtos.request.RegisterRequest;
import com.moonstack.dtos.request.UserRequest;
import com.moonstack.dtos.request.UserUpdateRequest;
import com.moonstack.dtos.response.UserResponse;
import com.moonstack.response.ApiResponse;
import com.moonstack.response.PageResponse;
import com.moonstack.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController
{
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> add(@RequestBody UserRequest userRequest)
    {
        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(false)
                .data(userService.add(userRequest))
                .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getById(@PathVariable("id") String id)
    {
        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(false)
                .data(userService.getById(id))
                .build();

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>> getAll(
                                        @RequestParam Integer page,
                                        @RequestParam Integer size)
    {
        ApiResponse<PageResponse<UserResponse>> response = ApiResponse.<PageResponse<UserResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(true)
                .data(userService.getAll(page,size))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> update(@PathVariable("id") String id, @RequestBody UserUpdateRequest updateRequest)
    {
        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(false)
                .data(userService.update(id,updateRequest))
                .build();

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> userActiveInactive(@PathVariable("id") String id)
    {
        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(false)
                .data(userService.userActiveInactive(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable("id") String id)
    {
        ApiResponse<String> response = ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(false)
                .data(userService.delete(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

//    @PutMapping("/changePassword/{id}")
//    public ResponseEntity<ApiResponse<String>> changePassword(@PathVariable("id") String id, @RequestBody ChangePasswordRequest request)
//    {
//        ApiResponse<String> response = ApiResponse.<String>builder()
//                .statusCode(HttpStatus.OK.value())
//                .message(Message.SUCCESS)
//                .multiple(false)
//                .data(userService.changePassword(id,request))
//                .build();
//
//        return new ResponseEntity<>(response,HttpStatus.OK);
//    }

    @GetMapping("/validate/{email}")
    public ResponseEntity<ApiResponse<Boolean>> validateUser(@PathVariable("email") String email)
    {
        ApiResponse<Boolean> response = ApiResponse.<Boolean>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(false)
                .data(userService.validateUser(email))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> add(@RequestBody RegisterRequest request)
    {
        userService.register(request);

        ApiResponse<String> response = ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(false)
                .data(Message.USER+Message.TAB+Message.REGISTERED+Message.TAB+Message.SUCCESSFULLY+Message.DOT)
                .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
