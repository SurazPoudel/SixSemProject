package com.ecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.beans.BeanUtils;

import com.ecommerce.entity.Address;
import com.ecommerce.entity.User;

import lombok.Data;

@Data
public class UserDto {

    private int id;

    @NotEmpty(message = "First name is required")
    private String firstName;
    @NotEmpty(message = "Last name is required")
    private String lastName;
    @Email(message = "Email should be valid")
    private String emailId;
    @Size(min = 8, max = 15, message = "Password should be between 8 to 15 characters")
    private String phoneNo;
    @NotEmpty(message = "Role is required")
    private String role;
    @NotNull(message = "Status is required")
    private Address address;
    @NotNull(message = "Seller is required")
    private UserDto seller;
    @NotEmpty(message = "Status is required")
    private String status;

    public static UserDto toUserDtoEntity(User user) {
        UserDto userDto = new UserDto();
        BeanUtils.copyProperties(user, userDto, "seller");
        return userDto;
    }

}
