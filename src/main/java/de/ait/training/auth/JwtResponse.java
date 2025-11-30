package de.ait.training.auth;

import lombok.Getter;

@Getter
public class JwtResponse {

    private String token;
    private String role;

    public JwtResponse(String token, String role) {
        this.token = token;
        this.role = role;
    }
}
