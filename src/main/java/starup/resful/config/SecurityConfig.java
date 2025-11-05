package starup.resful.config;

// 1. IMPORTS QUE FALTAVAM
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import starup.resful.repository.UsuarioRepository; // <-- Importa o novo repositório

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desabilitar CSRF para APIs REST
                .authorizeHttpRequests(auth -> auth
                        // Você precisa de um usuário com role "ROLE_ADMIN" para cadastrar empresas
                        .requestMatchers(HttpMethod.POST, "/empresas").hasRole("ADMIN")
                        // Você precisa de "ROLE_EMPRESA" para postar métricas ou ver relatórios
                        .requestMatchers("/metricas/**").hasRole("EMPRESA")
                        .requestMatchers("/relatorios/**").hasRole("EMPRESA")
                        // Qualquer outra requisição precisa estar autenticada
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults()); // Usar autenticação Basic Auth
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // O mesmo encoder que usamos para salvar a senha "admin123" no V1.sql
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(UsuarioRepository usuarioRepository) {
        // Esta é a lógica que diz ao Spring Security como buscar um usuário
        return username -> usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));
    }
}