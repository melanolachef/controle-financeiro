package com.lucas.financeiro;

import com.lucas.financeiro.model.Usuario;
import com.lucas.financeiro.model.Categoria;
import com.lucas.financeiro.repository.UsuarioRepository;
import com.lucas.financeiro.repository.CategoriaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FinanceiroApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinanceiroApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(UsuarioRepository usuarioRepo, CategoriaRepository catRepo,
            PasswordEncoder encoder) {
        return args -> {
            usuarioRepo.findByUsername("lucas").ifPresentOrElse(
                    user -> {
                        user.setPassword(encoder.encode("admin123"));
                        usuarioRepo.save(user);
                        System.out.println("Senha do usuário 'lucas' atualizada!");
                    },
                    () -> {
                        Usuario user = new Usuario();
                        user.setUsername("lucas");
                        user.setPassword(encoder.encode("admin123"));
                        user.setRole("ADMIN");
                        usuarioRepo.save(user);
                        System.out.println("Usuário 'lucas' criado com sucesso!");
                    });

            if (catRepo.count() == 0) {
                catRepo.save(new Categoria(null, "Alimentação", "bi-egg-fried", "#ef4444"));
                catRepo.save(new Categoria(null, "Transporte", "bi-car-front", "#f59e0b"));
                catRepo.save(new Categoria(null, "Lazer", "bi-controller", "#8b5cf6"));
                catRepo.save(new Categoria(null, "Saúde", "bi-heart-pulse", "#22c55e"));
                catRepo.save(new Categoria(null, "Moradia", "bi-house", "#3b82f6"));
                catRepo.save(new Categoria(null, "Educação", "bi-book", "#06b6d4"));
                System.out.println("Categorias iniciais criadas!");
            }
        };
    }
}
