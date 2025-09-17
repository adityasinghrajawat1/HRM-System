package com.moonstack.controller;

import com.moonstack.constants.Message;
import com.moonstack.dtos.request.AuthRequest;
import com.moonstack.dtos.response.AuthResponse;
import com.moonstack.dtos.response.SessionLogsResponse;
import com.moonstack.jwt.JwtService;
import com.moonstack.response.ApiResponse;
import com.moonstack.response.PageResponse;
import com.moonstack.service.AuthService;
import com.moonstack.service.SessionLogsService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@Tag(name = "Login &  Logout API's", description = "Operations related to user management")
public class AuthController
{
    @Autowired
    private AuthService authService;

    @Autowired
    private SessionLogsService sessionLoginService;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtService jwtService;

//    @Autowired
//    private ServletContext context;
//
//    @Autowired
//    private HttpServletRequest request;

//    @PostMapping("/login/{c}")
//    public ResponseEntity<ApiResponse<String>> login(@PathVariable("c") int c)
//    {
////        context.setAttribute("username", "Rererea123");
////
////        String token = request.getHeader("access-token").toString();
////        System.out.println(token);
//
//        ApiResponse<String> response = ApiResponse.<String>builder()
//                .statusCode(HttpStatus.OK.value())
//                .message(Message.SUCCESS)
//                .multiple(false)
//                .data(authService.login(c))
//                .build();
//
//        return new ResponseEntity<>(response,HttpStatus.OK);
//    }
//
//    @PostMapping("/logout/{c}")
//    public ResponseEntity<ApiResponse<String>> logout(@PathVariable("c") int c)
//    {
//        context.setAttribute("username", "Rererea123");
//
//        String token = request.getHeader("access-token").toString();
//        System.out.println(token);
//
//        ApiResponse<String> response = ApiResponse.<String>builder()
//                .statusCode(HttpStatus.OK.value())
//                .message("success")
//                .multiple(false)
//                .data(authService.logout(c))
//                .build();
//
//        return new ResponseEntity<>(response,HttpStatus.OK);
//    }
//
//    @GetMapping("/getAll")
//    public ResponseEntity<ApiResponse<?>> getAll(
//            @RequestParam(defaultValue = "0") Integer page,
//            @RequestParam(defaultValue = "10") Integer size) {
//
//        ApiResponse<PageResponse<SessionLogsResponse>> response = ApiResponse.<PageResponse<SessionLogsResponse>>builder()
//                .statusCode(HttpStatus.OK.value())
//                .message(Message.SUCCESS)
//                .multiple(true)
//                .data(sessionLoginService.getAll(page,size))
//                .build();
//
//        return new ResponseEntity<>(response,HttpStatus.OK);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<ApiResponse<SessionLogsResponse>> getById(@PathVariable("id") String id)
//    {
//        ApiResponse<SessionLogsResponse> response = ApiResponse.<SessionLogsResponse>builder()
//                .statusCode(HttpStatus.OK.value())
//                .message(Message.SUCCESS)
//                .multiple(false)
//                .data(sessionLoginService.getById(id))
//                .build();
//        return new ResponseEntity<>(response,HttpStatus.OK);
//    }

@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody AuthRequest request) {
    try {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        if (auth.isAuthenticated()) {
            AuthResponse authResponse = authService.login(request);
            return ResponseEntity.ok(authResponse);
        }
    } catch (Exception e) {
        log.error("login failed : {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
}
}
