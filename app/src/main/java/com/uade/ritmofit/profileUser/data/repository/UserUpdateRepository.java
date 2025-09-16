package com.uade.ritmofit.profileUser.data.repository;

import com.uade.ritmofit.profileUser.data.api.model.UserUpdateDTO;

public interface UserUpdateRepository {
    void updateUser(Long id, UserUpdateDTO user, RepositoryCallback<String> callback);
}