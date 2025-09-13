package com.uade.ritmofit.service;

import com.uade.ritmofit.data.api.model.LoginRequest;
import com.uade.ritmofit.data.api.model.ValidateRequest;
import com.uade.ritmofit.data.api.model.UserDTO;
import com.uade.ritmofit.data.repository.RepositoryCallback;
import com.uade.ritmofit.data.repository.UserRepository;

import java.util.Map;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void login(LoginRequest request, RepositoryCallback<String> callback) {
        userRepository.login(request, callback);
    }

    @Override
    public void validateOtp(ValidateRequest request, RepositoryCallback<Map<String, Object>> callback) {
        userRepository.validateOtp(request, callback);
    }

    @Override
    public void updateUser(Long id, UserDTO userDTO, RepositoryCallback<String> callback) {
        userRepository.updateUser(id, userDTO, callback);
    }
}