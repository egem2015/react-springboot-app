package com.example.reactspringbootapp.service;/*
 * Adem Yilmaz
 *
 */
// src/main/java/com/example/reactspringbootapp/payload/request/UserCreationRequest.java

import java.util.Set; // Veya List<String> de olabilir, frontend'den nasıl gönderdiğinize bağlı

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class UserCreationRequest {
    @NotBlank
    @Size(min = 3, max = 20)
    private String username;

    @NotBlank
    @Size(max = 50)
    @Email
    private String email;

    @NotBlank
    @Size(min = 6, max = 40)
    private String password;

    private Set<String> roles; // Frontend'den string listesi olarak gelecek roller (ör: ["ROLE_USER", "ROLE_ADMIN"])

    // Getter and Setter methods
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}