package com.example.Curso_Java.Config;

import com.example.Curso_Java.Entities.Users;
import com.example.Curso_Java.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class UserDetailsServicesImpl implements UserDetailsService {

    @Autowired
    private UserRepository _userRepository;


    @Transactional
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = this._userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado" + username));

        return new User(user.getUsername(), user.getPassword(), true, true, true, true,
                user.getAuthorities());
    }
}
