package com.uade.ritmofit.profileUser.service;


import com.uade.ritmofit.profileUser.data.api.model.UserUpdateDTO;
import com.uade.ritmofit.profileUser.data.repository.RepositoryCallback;
import com.uade.ritmofit.profileUser.data.repository.UserUpdateRepository;

public class UserUpdateServiceImpl implements UserUpdateService {

    private final UserUpdateRepository userUpdateRepository;

    public UserUpdateServiceImpl(UserUpdateRepository  userUpdateRepository) {
        this.userUpdateRepository = userUpdateRepository;
    }
    @Override
    public void updateUser(Long id, UserUpdateDTO userDTO, RepositoryCallback<String> callback) {
        userUpdateRepository.updateUser(id, userDTO, callback);
    }
}