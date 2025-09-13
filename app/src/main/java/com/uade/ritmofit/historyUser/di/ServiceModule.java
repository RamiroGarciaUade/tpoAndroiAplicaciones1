package com.uade.ritmofit.di;

import com.uade.ritmofit.data.repository.UserRepository;
import com.uade.ritmofit.service.UserService;
import com.uade.ritmofit.service.UserServiceImpl;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class ServiceModule {

    @Provides
    @Singleton
    public UserService provideUserService(UserRepository userRepository) {
        return new UserServiceImpl(userRepository);
    }
}
