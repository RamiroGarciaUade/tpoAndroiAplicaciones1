package com.uade.ritmofit.profileUser.data.api.model;

public class UserUpdateDTO {
    private String firstName;
    private String lastName;
    private String email;

    private String foto;

    public UserUpdateDTO(String firstName, String lastName, String email , String foto) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.foto= foto;
    }

    // Getters y Setters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public  String getFoto(){return foto;}
}
