package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.dtos.auth.LoginRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.auth.LoginResponseDTO;
import dev.portfolio.gerenciartarefas.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager manager;
    private final JwtService jwt;


    public AuthService(AuthenticationManager manager, JwtService jwt) {
        this.manager = manager;
        this.jwt = jwt;
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        manager.authenticate(new UsernamePasswordAuthenticationToken(dto.email(), dto.senha()));

        return new LoginResponseDTO(jwt.gerarToken(dto.email()), "Bearer", jwt.getExpiration());
    }
}
