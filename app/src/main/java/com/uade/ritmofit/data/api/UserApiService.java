package com.uade.ritmofit.data.api;

import com.uade.ritmofit.data.api.model.LoginRequest;
import com.uade.ritmofit.data.api.model.ValidateRequest;
import com.uade.ritmofit.data.api.model.UserDTO;
import com.uade.ritmofit.data.api.model.UserResponse;

import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
public interface UserApiService {
    @POST("auth/login")
    Call<String> login(@Body LoginRequest loginRequest);

    @POST("auth/validate")
    Call<Map<String, Object>> validate(@Body ValidateRequest validateRequest);

    @PUT("auth/update/{id}")
    Call<String> updateUser(@Path("id") Long id, @Body UserDTO userDTO);
}
