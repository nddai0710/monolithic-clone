package vn.daijava.controller.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import vn.daijava.common.UserStatus;
import vn.daijava.common.UserType;

@Getter
@Setter
@Builder
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String phoneNumber;
    private UserStatus status;
    private UserType type;
    // Tuyệt đối không trả về trường password
}