package com.moonstack.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Inheritance
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class SessionLogs extends AbstractPersistable
{
    private String action; // login logout
    private String reason; // why ??
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
