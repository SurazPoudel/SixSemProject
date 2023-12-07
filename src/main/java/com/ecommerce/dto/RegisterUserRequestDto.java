package com.ecommerce.dto;

import jakarta.validation.constraints.*;
import org.springframework.beans.BeanUtils;

import com.ecommerce.entity.User;

import lombok.Data;

@Data
public class RegisterUserRequestDto {
    @NotNull(message = "First name is required")
    @NotEmpty(message = "First name is required")
    //only accept characters
    @Pattern(regexp = "^[a-zA-Z]*$", message = "First name should contain only characters")
    private String firstName;
    @NotNull(message = "Last name is required")
    @NotEmpty(message = "Last name is required")
    //only accept characters
    @Pattern(regexp = "^[a-zA-Z]*$", message = "Last name should contain only characters")
    private String lastName;
    @Email
    private String emailId;
    @NotNull(message = "Password is required")
    @NotEmpty(message = "Password is required")
    private String password;
    @NotNull(message = "Phone number is required")
    @Size(min = 10, max = 10, message = "Phone number should be 10 digits")
    private String phoneNo;
    @NotNull(message = "Role is required")
    private String role;
    @NotNull(message = "Street is required")
    @NotEmpty(message = "Street is required")
    private String street;
    @NotNull(message = "City is required")
    @NotEmpty(message = "City is required")
    private String city;
    @NotNull(message = "Pincode is required")
    @NotEmpty(message = "Pincode is required")
    private int pincode;
    @NotNull(message = "Seller id is required")
    @NotEmpty(message = "Seller id is required")
    private int sellerId;   // seller id for delivery person

    public static User toUserEntity(RegisterUserRequestDto registerUserRequestDto) {
        User user = new User();
        BeanUtils.copyProperties(registerUserRequestDto, user);
        return user;
    }

}
