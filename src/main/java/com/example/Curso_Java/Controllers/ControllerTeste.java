package com.example.Curso_Java.Controllers;


import com.example.Curso_Java.Dto.TokenResponse;
import com.example.Curso_Java.Dto.UserDTO;
import com.example.Curso_Java.SecurityJwt.TokenService;
import com.example.Curso_Java.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/V1/ControllerTeste")
public class ControllerTeste {

    @Autowired
    private AuthenticationManager _authenticationManager;

    @Autowired
    private UserService _userService;

    @Autowired
    private TokenService _tokenService;

    @PostMapping("/Testando")
    public ResponseEntity login(@RequestBody UserDTO userDTO, HttpServletRequest request){

            var UserNamePassword = new UsernamePasswordAuthenticationToken(userDTO.Usuario(), userDTO.Senha());

            Authentication authentication = this._authenticationManager.authenticate(UserNamePassword);
            System.out.println("User authorities: " + authentication.getAuthorities());

            var token = _tokenService.generateToken((User) authentication.getPrincipal());

            if (authentication.isAuthenticated()){
               return ResponseEntity.ok(new TokenResponse(token));
            }

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(userDTO);
    }
}
