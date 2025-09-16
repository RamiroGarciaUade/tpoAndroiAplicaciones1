package com.uade.ritmofit.profileUser.data.api.model;

public class UserUpdateResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    private String foto;

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public  String getFoto(){return foto;}
}
