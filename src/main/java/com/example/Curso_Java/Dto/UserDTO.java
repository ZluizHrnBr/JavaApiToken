package com.example.Curso_Java.Dto;

import java.util.List;

public record UserDTO(String Usuario, String Senha, List<Enum> Permissions) {
}
