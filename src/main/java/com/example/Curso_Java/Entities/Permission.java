package com.example.Curso_Java.Entities;


import com.example.Curso_Java.Enums.RoleName;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_permission")
public class Permission implements GrantedAuthority {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID Id_permission;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, name = "role")
    private RoleName Role;

    @ManyToMany(mappedBy = "Permissions")
    private List<Users> Users = new ArrayList<>();

    public Permission() {

    }

    @Override
    public String getAuthority() {
        return this.Role.toString();
    }

    public UUID getId_permission() {
        return Id_permission;
    }

    public void setId_permission(UUID id_permission) {
        Id_permission = id_permission;
    }

    public RoleName getRole() {
        return Role;
    }

    public void setRole(RoleName role) {
        Role = role;
    }
}
