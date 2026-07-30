package vn.daijava.service;

import vn.daijava.controller.request.UserCreationRequest;
import vn.daijava.controller.request.UserUpdateRequest;
import vn.daijava.controller.response.PageResponse;
import vn.daijava.controller.response.ProductResponse;
import vn.daijava.controller.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreationRequest request);
    UserResponse updateUser(Long id, UserUpdateRequest request);
    UserResponse getUserById(Long id);
    PageResponse<UserResponse> getAllUsers(int page, int size);
    void deleteUser(Long id);
}