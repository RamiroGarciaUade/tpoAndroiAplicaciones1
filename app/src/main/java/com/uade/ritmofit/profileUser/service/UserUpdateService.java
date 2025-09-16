package com.uade.ritmofit.profileUser.service;


import com.uade.ritmofit.profileUser.data.repository.RepositoryCallback;
import com.uade.ritmofit.profileUser.data.api.model.UserUpdateDTO;

import java.util.Map;

public interface UserUpdateService {

    void updateUser(Long id, UserUpdateDTO userDTO, RepositoryCallback<String> callback);
}
