package com.uade.ritmofit.profileUser.data.api;

import com.uade.ritmofit.data.api.model.LoginRequest;
import com.uade.ritmofit.data.api.model.ValidateRequest;
import com.uade.ritmofit.data.api.model.UserDTO;
import com.uade.ritmofit.profileUser.data.api.model.UserUpdateDTO;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.PUT;
import retrofit2.http.Path;
public interface UserUpdateApiService {

    @PUT("auth/update/{id}")
    Call<String> updateUser(@Path("id") Long id, @Body UserUpdateDTO userDTO);
}
