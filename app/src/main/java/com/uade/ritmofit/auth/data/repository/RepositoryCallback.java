package com.uade.ritmofit.data.repository;

public interface RepositoryCallback<T> {
    void onSuccess(T data);
    void onError(Throwable throwable);
}
