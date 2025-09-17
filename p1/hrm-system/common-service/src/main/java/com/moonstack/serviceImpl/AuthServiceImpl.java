package com.moonstack.serviceImpl;

import com.moonstack.constants.Message;
import com.moonstack.dtos.request.AuthRequest;
import com.moonstack.dtos.request.RefreshTokenRequest;
import com.moonstack.dtos.request.SessionLogsRequest;
import com.moonstack.dtos.response.AuthResponse;
import com.moonstack.entity.RefreshToken;
import com.moonstack.entity.User;
import com.moonstack.jwt.JwtService;
import com.moonstack.service.AuthService;
import com.moonstack.service.RefreshTokenService;
import com.moonstack.service.SessionLogsService;
import com.moonstack.service.UserService;
import com.moonstack.utils.JwtTokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService
{
    @Autowired
    private SessionLogsService sessionLoginService;

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtService jwtService;


//    @Override
//    public String login(int count)
//    {
//        String result = "";
//        result = count % 2 == 0 ? "success" : "failed";
//        SessionLogsRequest request = SessionLogsRequest.builder()
//    //            .username(context.getAttribute("username").toString())
//                .action(Message.LOGIN)
//                .reason(result.equalsIgnoreCase("success") ? result : null)
//                .build();
//        sessionLoginService.add(request);
//        return result;
//    }

//    @Override
//    public String logout(int count)
//    {
//        String result = "";
//        result = count % 2 == 0 ? "success" : "failed";
//        SessionLoginRequest request = SessionLoginRequest.builder()
//              //  .username(context.getAttribute("username").toString())
//                .action(Message.LOGOUT)
//                .reason(result.equalsIgnoreCase("success") ? result : null)
//                .build();
//        sessionLoginService.add(request);
//        return result;
//    }

    @Override
    public AuthResponse login(AuthRequest authRequest) {
        User user = null;
        String accessToken = null;
        String refreshTokenValue = null;
        String reason = null;

        try {
            authRequest.validate();
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));
            UserDetails userDetails = userService.loadUserByUsername(user.getEmail());

            Set<String> roles = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toSet());

            accessToken = jwtService.generateToken(userDetails);
            RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getId());
            refreshTokenValue = refreshToken.getToken();

            return AuthResponse.builder()
                    .token(accessToken)
                    .refreshToken(refreshTokenValue)
                    .build();

        } catch (Exception ex) {
            reason = ex.getMessage();
            throw ex;
        } finally {
            SessionLogsRequest sessionLoginRequest = SessionLogsRequest.builder()
                    .action(Message.LOGIN)
                    .reason(reason)
                    .user(user)
                    .build();
            if (user != null) {
                new Thread(() -> {
                    try {
                        sessionLoginService.recordLogs(sessionLoginRequest);
                    } catch (Exception logEx) {
                      log.error("Session logging failed : {}", logEx.getMessage());
                    }
                }).start();
            }
        }
    }






    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        RefreshToken refreshToken = refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        User user = refreshToken.getUser();
        UserDetails userDetails = userService.loadUserByUsername(user.getEmail());

        Set<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());

        String newAccessToken = jwtTokenUtil.generateJwtToken(userDetails.getUsername(),user.getId(),roles);

        return AuthResponse.builder()
                .token(newAccessToken)
                .refreshToken(requestRefreshToken) // reuse until expiry
                .build();
    }


    @Override
    public String logout(String userId) {
        String reason =null;
        User user = userService.findById(userId);

        try {
            RefreshToken refreshToken = refreshTokenService.findByUser(user);

            // clear token and expiry and save
            refreshToken.setToken(null);
            refreshToken.setExpiryDate(null);
            refreshToken.setUpdatedAt(LocalDateTime.now());
            refreshTokenService.save(refreshToken);
        } catch (Exception ex)
        {
            reason = ex.getMessage();
        }        // run logout logging asynchronously (won't block method return)
        final User finalUser = user;
        String finalReason = reason;

        SessionLogsRequest logRequest = SessionLogsRequest.builder()
                .action(Message.LOGOUT)
                .reason(reason)
                .user(user)
                .build();

        new Thread(() -> {
            try {
                sessionLoginService.recordLogs(logRequest);
            } catch (Exception logEx) {
                logEx.printStackTrace();
            }
        }).start();

        return "Logout Successful";
    }

//    @Override
//    public String login(User user)
//    {
//        SessionLoginRequest request = SessionLoginRequest.builder()
//                .username(user.getFirstName().concat(" ").concat(user.getLastName()))
//                .action(Message.LOGIN)
//                .reason(Message.SUCCESS)
//                .build();
//        sessionLoginService.add(request);
//        return Message.SUCCESS;
//    }

}