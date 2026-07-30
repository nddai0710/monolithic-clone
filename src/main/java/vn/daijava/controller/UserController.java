package vn.daijava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vn.daijava.controller.request.UserCreationRequest;
import vn.daijava.controller.request.UserUpdateRequest;
import vn.daijava.controller.response.ApiResponse;
import vn.daijava.controller.response.PageResponse;
import vn.daijava.controller.response.ProductResponse;
import vn.daijava.controller.response.UserResponse;
import vn.daijava.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse createUser(@Valid @RequestBody UserCreationRequest request) {
        UserResponse response = userService.createUser(request);
        return ApiResponse.builder()
                .status(HttpStatus.CREATED.value())
                .message("User created successfully")
                .data(response)
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse updateUser(@PathVariable Long id,
                                  @Valid @RequestBody UserUpdateRequest request) {
        UserResponse response = userService.updateUser(id, request);
        return ApiResponse.builder()
                .status(HttpStatus.ACCEPTED.value())
                .message("User updated successfully")
                .data(response)
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse getUserById(@PathVariable Long id) {
        UserResponse response = userService.getUserById(id);
        return ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .message("User found")
                .data(response)
                .build();
    }

    @GetMapping
    public ApiResponse getAllUsers(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        PageResponse<UserResponse> response = userService.getAllUsers(page, size);
        return ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Users list")
                .data(response)
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ApiResponse.builder()
                .status(HttpStatus.RESET_CONTENT.value())
                .message("User deleted successfully")
                .build();
    }
}