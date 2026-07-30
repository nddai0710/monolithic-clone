package vn.daijava.controller.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import vn.daijava.common.UserStatus;
import vn.daijava.common.UserType;

@Getter
@Setter
public class UserUpdateRequest {

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    private String phoneNumber;

    private UserStatus status;

    private UserType type;
}