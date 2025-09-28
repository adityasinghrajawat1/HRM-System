package com.moonstack.controller;

import com.moonstack.constants.Message;
import com.moonstack.dtos.request.AuthRequest;
import com.moonstack.dtos.response.SessionLogsResponse;
import com.moonstack.response.ApiResponse;
import com.moonstack.response.PageResponse;
import com.moonstack.service.AuthService;
import com.moonstack.service.SessionLogsService;
import com.moonstack.utils.JwtUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/auth")
@Slf4j
@Tag(name = "Login &  Logout API's", description = "Operations related to user management")
public class AuthController
{
    @Autowired
    private AuthService authService;

    @Autowired
    private SessionLogsService sessionLoginService;

    @Autowired
    private ServletContext context;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest loginRequest) {

        log.info("login calling....");
        String email = "",password = "",token = "";
        if (loginRequest.getEmail()!=null && !loginRequest.getEmail().isEmpty()){
            email = loginRequest.getEmail();
        }
        if (loginRequest.getPassword()!=null && !loginRequest.getPassword().isEmpty()){
            password = loginRequest.getPassword();
        }
        if (email.contains("@") && password.startsWith("p")) {
            token = jwtUtil.generateToken(loginRequest.getEmail(), List.of("USER","ADMIN"));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
        }
        Map<String, String> response = new HashMap<>();
        response.put("token", token);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/logout")
    public ResponseEntity<?> logout() {

        Map<String, String> response = new HashMap<>();
        response.put("Msg", "Logged Out");

        return ResponseEntity.ok(response);
    }
}
