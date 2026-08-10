package vn.daijava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.daijava.controller.request.AuthenticationRequest;
import vn.daijava.controller.request.AuthenticationResponse;
import vn.daijava.controller.response.ApiResponse;
import vn.daijava.service.AuthenticaitonService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticaitonService authenticaitonService;

    @PostMapping("/login")
    public ApiResponse login(@Valid @RequestBody AuthenticationRequest request) {
        AuthenticationResponse response = authenticaitonService.authenticate(request);

        return ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .message("login success")
                .data(response)
                .build();
    }
}
