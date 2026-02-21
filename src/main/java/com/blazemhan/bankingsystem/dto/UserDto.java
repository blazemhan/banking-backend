package com.blazemhan.bankingsystem.dto;

import com.blazemhan.bankingsystem.entity.User;
import lombok.Data;

@Data
public class UserDto {

    private String id;
    private String firstname;
    private String lastname;
    private String email;

    public UserDto(User user) {
        this.id= user.getUserId();
        this.firstname = user.getFirstName();
        this.lastname = user.getLastName();
        this.email = user.getEmail();
    }
}
