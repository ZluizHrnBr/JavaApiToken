package com.example.Curso_Java.Enums;

public enum RoleName {
    ROLE_ADMIN("ADMINISTRADOR"),
    ROLE_USER("USUARIO");

    private String description;

    RoleName(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }
}
