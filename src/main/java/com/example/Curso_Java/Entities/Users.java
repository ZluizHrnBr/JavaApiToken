package com.example.Curso_Java.Entities;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_user")
public class Users  implements  UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID Id_user;

    @Column(nullable = false, unique = true, name = "usuario")
    private String Usuario;

    @Column(nullable = false, unique = false, name = "senha")
    private String Senha;

    @ManyToMany
    @JoinTable(
            name = "tb_users_permission",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private List<Permission> Permissions = new ArrayList<>();

    public Users(){

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.Permissions;
    }

    @Override
    public String getPassword() {
        return this.Senha;
    }

    @Override
    public String getUsername() {
        return this.Usuario;
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public UUID getId_user() {
        return Id_user;
    }

    public void setId_user(UUID id_user) {
        Id_user = id_user;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String usuario) {
        Usuario = usuario;
    }

    public String getSenha() {
        return Senha;
    }

    public void setSenha(String senha) {
        Senha = senha;
    }

    public List<Enum> getPermissions() {
        List<Enum> roles = new ArrayList<>();
        for (Permission permission: this.Permissions) {
            roles.add(permission.getRole());
        }
        return roles;
    }

    public void setPermissions(List<Permission> permissions) {
        Permissions = permissions;
    }
}
