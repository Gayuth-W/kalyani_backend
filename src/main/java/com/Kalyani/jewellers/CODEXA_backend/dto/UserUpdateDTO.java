package com.Kalyani.jewellers.CODEXA_backend.dto;
import com.Kalyani.jewellers.CODEXA_backend.model.Role;
import lombok.Data;

@Data
public class UserUpdateDTO {
    private String userFname;
    private String userLname;
    private String email;
    private boolean active;
    private Role role;
}