package com.ra.demo.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserRegisterDTO {
    @NotBlank(message = "username not blank")
    private String username;

    @NotBlank(message = "password not blank")
    private String password;

    @NotBlank(message = "email not blank")
    private String email;

    @NotBlank(message = "phone not blank")
    private String phone;

    @NotBlank(message = "role can not blank")
    private String role;
}
