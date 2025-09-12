package com.moonstack.service;

import com.moonstack.dtos.request.SessionLogsRequest;
import com.moonstack.dtos.response.SessionLogsResponse;
import com.moonstack.response.PageResponse;

public interface SessionLogsService
{
//    String add(SessionLogsRequest request);
//
//    PageResponse<SessionLogsResponse> getAll(Integer page, Integer size);
//
//    SessionLogsResponse getById(String id);

    void recordLogs(SessionLogsRequest request);
}
