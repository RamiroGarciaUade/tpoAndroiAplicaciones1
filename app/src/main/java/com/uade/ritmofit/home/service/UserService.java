package com.uade.ritmofit.service;

import com.uade.ritmofit.data.api.model.LoginRequest;
import com.uade.ritmofit.data.api.model.ValidateRequest;
import com.uade.ritmofit.data.api.model.UserDTO;
import com.uade.ritmofit.data.repository.RepositoryCallback;

import java.util.Map;

public interface UserService {

    void login(LoginRequest request, RepositoryCallback<String> callback);

    void validateOtp(ValidateRequest request, RepositoryCallback<Map<String, Object>> callback);

    void updateUser(Long id, UserDTO userDTO, RepositoryCallback<String> callback);
}
