package com.uade.ritmofit.data.api.model;

public class LoginRequest {
    private String email;

    public LoginRequest(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
