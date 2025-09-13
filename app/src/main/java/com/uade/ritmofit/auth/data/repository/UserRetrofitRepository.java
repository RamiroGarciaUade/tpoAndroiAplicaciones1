package com.uade.ritmofit.data.repository;

import com.uade.ritmofit.data.api.UserApiService;
import com.uade.ritmofit.data.api.model.LoginRequest;
import com.uade.ritmofit.data.api.model.ValidateRequest;
import com.uade.ritmofit.data.api.model.UserDTO;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserRetrofitRepository implements UserRepository {
    private final UserApiService apiService;

    public UserRetrofitRepository(UserApiService apiService) {
        this.apiService = apiService;
    }
    public void login(LoginRequest request, RepositoryCallback<String> callback) {
        apiService.login(request).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError(new Exception("Error en login: " + response.code()));
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                callback.onError(t);
            }
        });
    }

    public void validateOtp(ValidateRequest request, RepositoryCallback<Map<String, Object>> callback) {
        apiService.validate(request).enqueue(new Callback<Map<String, Object>>() {
            @Override
            public void onResponse(Call<Map<String, Object>> call, Response<Map<String, Object>> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError(new Exception("Error al validar OTP: " + response.code()));
                }
            }

            @Override
            public void onFailure(Call<Map<String, Object>> call, Throwable t) {
                callback.onError(t);
            }
        });
    }

    public void updateUser(Long id, UserDTO user, RepositoryCallback<String> callback) {
        apiService.updateUser(id, user).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError(new Exception("Error al actualizar usuario: " + response.code()));
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                callback.onError(t);
            }
        });
    }
}
