package starup.resful.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import starup.resful.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método mágico do Spring Data JPA:
    // Ele automaticamente cria a consulta SQL para "buscar um usuário pelo seu username"
    Optional<Usuario> findByUsername(String username);
}
