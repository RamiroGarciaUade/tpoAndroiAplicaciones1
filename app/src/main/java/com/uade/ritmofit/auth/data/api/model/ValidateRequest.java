package com.uade.ritmofit.data.api.model;

public class ValidateRequest {
    private String email;
    private String code;

    public ValidateRequest(String email, String code) {
        this.email = email;
        this.code = code;
    }

    public String getEmail() {
        return email;
    }

    public String getCode() {
        return code;
    }
}
