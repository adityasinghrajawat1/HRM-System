package com.moonstack.serviceImpl;

import com.moonstack.constants.Message;
import com.moonstack.dtos.request.*;
import com.moonstack.dtos.response.UserResponse;
import com.moonstack.entity.Role;
import com.moonstack.entity.User;
import com.moonstack.exception.AlreadyPresentException;
import com.moonstack.exception.NotFoundException;
import com.moonstack.exception.RequestFailedException;
import com.moonstack.repository.UserRepository;
import com.moonstack.response.PageResponse;
import com.moonstack.service.AuthService;
import com.moonstack.service.SessionLogsService;
import com.moonstack.service.UserService;
import com.moonstack.transformer.UserTransformer;
import com.moonstack.utils.Helper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService
{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SessionLogsService sessionLoginService;

    @Override
    public UserResponse add(UserRequest request)
    {
        request.validate();

        if (userRepository.existsByEmail(request.getEmail()))
            throw new AlreadyPresentException(Message.USER+Message.TAB+Message.ALREADY+Message.TAB+Message.REGISTERED+Message.DOT);

        User user = UserTransformer.convertUserRequestToUser(request);

        user.setTemp_password(Helper.getBase64Encoded(Helper.getRandomPassword(request.getFirstName(),request.getLastName())));
        user.setAcc_type(Message.INITIATED);

        userRepository.save(user);
        return UserTransformer.convertUserToUserResponse(user);
    }

    @Override
    public UserResponse getById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(Message.USER+Message.TAB+Message.NOT+Message.TAB+Message.FOUND+Message.DOT));
        return UserTransformer.convertUserToUserResponse(user);
    }

    @Override
    public PageResponse<UserResponse> getAll(Integer page, Integer size)
    {
        List<UserResponse> responseList;
        int totalPages = 0;
        int totalElements = 0;

        if (page != null && size != null)
        {
            Pageable pageable = PageRequest.of(page,size);
            Page<User> userResponses = userRepository.findAll(pageable);
            responseList = userResponses.get().map(UserTransformer::convertUserToUserResponse).toList();
            totalElements =(int) userResponses.getTotalElements();
            totalPages = userResponses.getTotalPages();
        }
        else
        {
            responseList = userRepository.findAll().stream().map(UserTransformer::convertUserToUserResponse).toList();
            totalElements = responseList.size();
        }
        return  PageResponse.<UserResponse>builder()
                .data(responseList)
                .elements(totalElements)
                .totalPages(totalPages)
                .pageNo(page)
                .limit(size)
                .build();
    }

    @Override
    public UserResponse update(String id, UserUpdateRequest updateRequest)
    {
        updateRequest.validate();

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(Message.USER+Message.TAB+Message.NOT+Message.TAB+Message.FOUND+Message.DOT));

        if(!existingUser.getAcc_type().equals(Message.ACTIVATED))
            throw new NotFoundException(Message.FAILED+Message.TAB+Message.COLON+Message.TAB+
                                        Message.ONLY+Message.TAB+Message.ACTIVATED+Message.TAB+
                                        Message.USERS+Message.TAB+Message.CAN+Message.TAB+
                                        Message.UPDATE+Message.TAB+Message.THEIR+Message.TAB+
                                        Message.PROFILE+Message.DOT);

        // Profile update failed: Only activated users can update their profile.
        existingUser.setFirstName(updateRequest.getFirstName());
        existingUser.setLastName(updateRequest.getLastName());
        existingUser.setTemp_password(Helper.getBase64Encoded(updateRequest.getPassword()));
        existingUser.setPassword(Helper.getBase64Encoded(updateRequest.getPassword()));

        userRepository.save(existingUser);
        return UserTransformer.convertUserToUserResponse(existingUser);
    }

    @Override
    public UserResponse userActiveInactive(String id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(Message.USER+Message.TAB+Message.NOT+Message.TAB+Message.FOUND+Message.DOT));

        user.setIsActive(user.getIsActive()?false:true);
        userRepository.save(user);
        return UserTransformer.convertUserToUserResponse(user);
    }

    @Override
    public String delete(String id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(Message.USER+Message.TAB+Message.NOT+Message.TAB+Message.FOUND+Message.DOT));

        userRepository.deleteById(id);
        return Message.USER+Message.TAB+Message.DELETED+Message.TAB+Message.SUCCESSFULLY+Message.DOT;
    }

//    @Override
//    public String changePassword(String id, ChangePasswordRequest request)
//    {
//        request.validate();
//        User user = userRepository.findById(id)
//                .orElseThrow(() -> new NotFoundException(Message.USER+Message.TAB+Message.NOT+
//                                                         Message.TAB+Message.FOUND+Message.DOT));
//
//        if (!user.getTemp_password().equals(request.getOldPassword()))
//            throw new RequestFailedException(Message.INVALID+Message.TAB+Message.OLD_PASSWORD+
//                                             Message.DOT);
//
//        if (!request.getNewPassword().equals(request.getConfirmPassword()))
//            throw new RequestFailedException(Message.CONFIRM_PASSWORD+Message.TAB+
//                                             Message.DID+Message.TAB+Message.NOT+
//                                             Message.TAB+Message.MATCH+Message.DOT);
//
//        user.setPassword(Helper.getBase64Encoded(request.getNewPassword()));
//        user.setTemp_password(Helper.getBase64Encoded(request.getNewPassword()));
//        user.setAcc_type(Message.ACTIVATED);
//        userRepository.save(user);
//
//        SessionLogsRequest sessionLoginRequest = SessionLogsRequest.builder()
//                //.username(user.getFirstName().concat(" ").concat(user.getLastName()))
//                .userEmail(user.getEmail())
//                .reason(null)
//                .action(Message.LOGIN)
//                .build();
//        sessionLoginService.add(sessionLoginRequest);
//        return Message.PASSWORD+Message.TAB+Message.CHANGED+Message.TAB+Message.SUCCESSFULLY+Message.DOT;
//    }

    @Override
    public Boolean validateUser(String email)
    {
        return userRepository.existsByEmail(email);
    }

    @Override
    public User loadUserByUsername(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException(Message.USER+Message.TAB+Message.NOT+
                        Message.TAB+Message.FOUND+Message.DOT));
    }

    @Override
    public User findById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

    }

    @Override
    public void register(RegisterRequest request) {
        if(userRepository.existsByEmail(request.getEmail())) {
            throw new AlreadyPresentException(Message.EMAIL+Message.TAB+Message.ALREADY+Message.TAB+Message.PRESENT+Message.DOT);
        }

        User user = new User();
        user.setId(Helper.generateId());
        user.setEmail(request.getEmail());
        user.setTemp_password(Helper.getBase64Encoded(request.getPassword()));
        user.setPassword(Helper.getBase64Encoded(request.getPassword()));

        // Create Role entities owned by this user
        if (request.getRoles() != null) {
            for (String roleName : request.getRoles()) {
                Role r = new Role();
                r.setId(Helper.generateId());
                r.setName(roleName);
                user.addRole(r); // sets both sides
            }
        }
        userRepository.save(user);
    }
}
