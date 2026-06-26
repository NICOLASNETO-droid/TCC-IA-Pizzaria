package com.pizzaria.config;

import com.pizzaria.entity.Produto;
import com.pizzaria.entity.Usuario;
import com.pizzaria.repository.ProdutoRepository;
import com.pizzaria.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(UsuarioRepository usuarioRepository, ProdutoRepository produtoRepository) {
        return args -> {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            if (usuarioRepository.count() == 0) {
                Usuario usuario = new Usuario();
                usuario.setNome("Admin");
                usuario.setEmail("admin@pizzaria.com");
                usuario.setSenha(encoder.encode("123456"));
                usuario.setPerfil("ADMIN");
                usuarioRepository.save(usuario);
            }

            if (produtoRepository.count() == 0) {
                Produto p1 = new Produto();
                p1.setNome("Pizza Calabresa");
                p1.setDescricao("Calabresa, queijo e cebola");
                p1.setPreco(new BigDecimal("45.90"));
                p1.setAtivo(true);
                produtoRepository.save(p1);

                Produto p2 = new Produto();
                p2.setNome("Pizza Mussarela");
                p2.setDescricao("Molho, queijo e orégano");
                p2.setPreco(new BigDecimal("39.90"));
                p2.setAtivo(true);
                produtoRepository.save(p2);
            }
        };
    }
}

