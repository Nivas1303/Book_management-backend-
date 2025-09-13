package com.js.book_management.DTO;
public class AuthResponseDTO {
    private String token;
    public AuthResponseDTO(String token) { this.token = token; }
    public String getToken() { return token; }
}
