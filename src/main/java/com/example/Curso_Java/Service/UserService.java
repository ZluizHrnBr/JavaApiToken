package com.example.Curso_Java.Service;

import ch.qos.logback.core.util.StringUtil;
import com.example.Curso_Java.Dto.UserDTO;
import com.example.Curso_Java.Entities.Users;
import com.example.Curso_Java.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository _userRepository;

    public UserService(){

    }

    @Transactional
    public UserDTO logarUsuario(UserDTO userDTO){
        Users user = this._userRepository.findByUsername(userDTO.Usuario())
                .orElseThrow(() -> new UsernameNotFoundException("usuário não encontrado"));

        if(!StringUtils.isEmpty(user.getUsuario())) {
            var novoUserDTO = new UserDTO(user.getUsername(), user.getPassword(), user.getPermissions());
            return novoUserDTO;

        }
        return null;
    }


}
