package com.uade.ritmofit.profileUser.data.repository;


import com.uade.ritmofit.profileUser.data.api.UserUpdateApiService;
import com.uade.ritmofit.profileUser.data.api.model.UserUpdateDTO;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class UserUpdateRetrofitRepository implements UserUpdateRepository {
    private final UserUpdateApiService apiService;

    public UserUpdateRetrofitRepository(UserUpdateApiService apiService) {
        this.apiService = apiService;
    }

    public void updateUser(Long id, UserUpdateDTO user, RepositoryCallback<String> callback) {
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
