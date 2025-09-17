package com.order_service.Model;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;       // returned from User Service
    private String name;
    private String email;
    private String role;
}
