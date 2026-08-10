package vn.daijava.controller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationRequest {

    @NotBlank(message = "Username cannot be left blank. ")
    private String username;

    @NotBlank(message = "Password cannot be left blank")
    private String password;
}
