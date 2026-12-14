package com.app.ecom.dto;

import com.app.ecom.enums.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    private String Id;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDto address;
}
