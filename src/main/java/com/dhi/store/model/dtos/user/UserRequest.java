package com.dhi.store.model.dtos.user;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {

    @NotBlank(message = "Name cannot be blank")
    String name;

    @Email
    String mail;
    Double fileLength;
    @NotBlank(message = "Password cannot be blank")
    String password;
}
