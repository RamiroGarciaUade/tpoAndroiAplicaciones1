package com.uade.ritmofit.di;

import com.uade.ritmofit.data.api.UserApiService;
import com.uade.ritmofit.data.repository.UserRepository;
import com.uade.ritmofit.data.repository.UserRetrofitRepository;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class RepositoryModule {

    @Provides
    @Singleton
    public UserRepository provideUserRepository(UserApiService apiService) {
        return new UserRetrofitRepository(apiService);
    }
}
