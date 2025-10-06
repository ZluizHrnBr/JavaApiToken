package com.example.Curso_Java.Repository;

import com.example.Curso_Java.Entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public interface UserRepository extends JpaRepository<Users, UUID> {

    @Query(nativeQuery = true, value = "SELECT * FROM tb_user u " +
            " WHERE u.usuario = :usuario")
    Optional<Users> findByUsername(@Param("usuario") String Usuario);

}
