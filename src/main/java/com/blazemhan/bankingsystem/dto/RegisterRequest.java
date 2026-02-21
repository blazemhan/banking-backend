package com.blazemhan.bankingsystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "FirstName cannot be blank")
    @JsonProperty("firstname")
    @Size(min = 3, max = 20, message = "FirstName must be between 3 and 20 characters")
    private String firstName;

    @NotBlank(message = "LastName cannot be blank")
    @JsonProperty("lastname")
    @Size(min = 3, max = 20, message = "LastName must be between 3 and 20 characters")
    private String lastName;

    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;
}
