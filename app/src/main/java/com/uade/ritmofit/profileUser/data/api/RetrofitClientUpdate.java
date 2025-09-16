package com.uade.ritmofit.profileUser.data.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import com.uade.ritmofit.profileUser.data.api.UserUpdateApiService;

public class RetrofitClientUpdate {
    private static final String BASE_URL = "http://10.0.2.2:8080/";
    private static Retrofit retrofit;

    public static UserUpdateApiService getUserApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(UserUpdateApiService.class);
    }
}
