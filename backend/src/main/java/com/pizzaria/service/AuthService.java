package com.pizzaria.service;

import com.pizzaria.dto.LoginRequestDTO;
import com.pizzaria.dto.LoginResponseDTO;
import com.pizzaria.dto.UsuarioResumoDTO;
import com.pizzaria.entity.Usuario;
import com.pizzaria.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarioRepository, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.jwtService = jwtService;
    }

    public LoginResponseDTO login(LoginRequestDTO request) {
        Usuario usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));
        if (!passwordEncoder.matches(request.senha(), usuario.getSenha())) {
            throw new RuntimeException("Credenciais inválidas");
        }
        return new LoginResponseDTO(
                jwtService.gerarToken(usuario),
                new UsuarioResumoDTO(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getPerfil())
        );
    }
}

