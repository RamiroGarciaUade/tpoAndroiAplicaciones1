package com.uade.ritmofit.data.repository;

import com.uade.ritmofit.data.api.model.LoginRequest;
import com.uade.ritmofit.data.api.model.ValidateRequest;
import com.uade.ritmofit.data.api.model.UserDTO;

import java.util.Map;

public interface UserRepository {
    void login(LoginRequest request, RepositoryCallback<String> callback);
    void validateOtp(ValidateRequest request, RepositoryCallback<Map<String, Object>> callback);
    void updateUser(Long id, UserDTO user, RepositoryCallback<String> callback);
}