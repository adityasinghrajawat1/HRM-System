package com.moonstack.dtos.request;


import com.moonstack.constants.Message;
import com.moonstack.entity.User;
import com.moonstack.exception.NotFoundException;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SessionLogsRequest {
    private String reason;
    private String action;
    private User user;

    public SessionLogsRequest(User user, String action, String reason){
        this.action = action;
        this.reason = reason;
        validateUser(user);
        this.user = user;
    }
    private void validateUser(User user){
        if (user==null){
            throw new NotFoundException(Message.NOT_FOUND);
        }
    }

}
