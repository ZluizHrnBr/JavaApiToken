package com.example.Curso_Java.Dto;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class TokenDTO  implements Serializable {

    private String username;
    private boolean authentication;
    private Date created;
    private Date expiration;
    private String accesToken;
    private String refreshToken;

    public TokenDTO(String username, boolean authentication, Date created, Date expiration,
                    String accesToken, String refreshToken) {
        this.username = username;
        this.authentication = authentication;
        this.created = created;
        this.expiration = expiration;
        this.accesToken = accesToken;
        this.refreshToken = refreshToken;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean isAuthentication() {
        return authentication;
    }

    public void setAuthentication(boolean authentication) {
        this.authentication = authentication;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public Date getExpiration() {
        return expiration;
    }

    public void setExpiration(Date expiration) {
        this.expiration = expiration;
    }

    public String getAccesToken() {
        return accesToken;
    }

    public void setAccesToken(String accesToken) {
        this.accesToken = accesToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TokenDTO tokenDTO = (TokenDTO) o;
        return authentication == tokenDTO.authentication && Objects.equals(username, tokenDTO.username) && Objects.equals(created, tokenDTO.created) && Objects.equals(expiration, tokenDTO.expiration) && Objects.equals(accesToken, tokenDTO.accesToken) && Objects.equals(refreshToken, tokenDTO.refreshToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, authentication, created, expiration, accesToken, refreshToken);
    }
}
