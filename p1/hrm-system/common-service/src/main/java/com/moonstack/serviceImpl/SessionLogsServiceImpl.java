package com.moonstack.serviceImpl;

import com.moonstack.constants.Message;
import com.moonstack.dtos.request.SessionLogsRequest;
import com.moonstack.dtos.response.SessionLogsResponse;
import com.moonstack.entity.SessionLogs;
import com.moonstack.exception.NotFoundException;
import com.moonstack.repository.SessionLogsRepository;
import com.moonstack.response.PageResponse;
import com.moonstack.service.SessionLogsService;
import com.moonstack.utils.Helper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SessionLogsServiceImpl implements SessionLogsService
{
    @Autowired
    private SessionLogsRepository repository;
//
//    @Override
//    public String add(SessionLogsRequest request)
//    {
//        SessionLogs sessionLogin = SessionLoginTransformer.convertSessionLoginRequestToSessionLogin(request);
//        repository.save(sessionLogin);
//        return  Message.SESSION+Message.TAB+Message.SAVED+Message.TAB+Message.SUCCESSFULLY+Message.DOT;
//
//    }
//
//    @Override
//    public PageResponse<SessionLogsResponse> getAll(Integer page, Integer size) {
//
//        List<SessionLogsResponse> responseList;
//        int totalPages = 0;
//        int totalElements = 0;
//
//        if (page != null && size != null)
//        {
//            Pageable pageable = PageRequest.of(page,size);
//            Page<SessionLogs> sessionLogins = repository.findAll(pageable);
//            responseList = sessionLogins.get().map(SessionLoginTransformer::convertSessionLoginToSessionLoginResponse).toList();
//            totalElements = (int) sessionLogins.getTotalElements();
//            totalPages = sessionLogins.getTotalPages();
//        }
//        else {
//            responseList = repository.findAll().stream().map(SessionLoginTransformer::convertSessionLoginToSessionLoginResponse).toList();
//            totalElements = responseList.size();
//        }
//        return PageResponse.<SessionLogsResponse>builder()
//                .data(responseList)
//                .elements(totalElements)
//                .totalPages(totalPages)
//                .pageNo(page)
//                .limit(size)
//                .build();
//    }
//
//    @Override
//    public SessionLogsResponse getById(String id) {
//        SessionLogs sessionLogin = repository.findById(id)
//                .orElseThrow(() -> new NotFoundException(Message.NOT+Message.TAB+Message.FOUND+Message.DOT));
//
//        return SessionLoginTransformer.convertSessionLoginToSessionLoginResponse(sessionLogin);
//    }

    @Override
    public String add(SessionLogsRequest request) {
        return "";
    }

    @Override
    public PageResponse<SessionLogsResponse> getAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public SessionLogsResponse getById(String id) {
        return null;
    }

    @Override
    public void recordLogs(SessionLogsRequest request) {
        SessionLogs logout = SessionLogs.builder()
                .id(Helper.generateId())
                .isActive(true)
                .deleted(false)
                .action(request.getAction())
                .reason(request.getReason())
                .status(request.getReason()==null?Message.SUCCESS:Message.FAIL)
                .user(request.getUser())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        repository.save(logout);
    }
}
