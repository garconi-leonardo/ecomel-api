package br.com.ecomel.repository;

import br.com.ecomel.domain.entity.Usuario;
import br.com.ecomel.domain.enums.StatusUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca usuário pelo código da carteira (identificador principal do usuário)
     */
    @Query("""
        SELECT u FROM Usuario u
        JOIN FETCH u.carteira c
        WHERE c.codigoCarteira = :codigo
          AND u.status = :status
    """)
    Optional<Usuario> findByCodigoCarteira(
            @Param("codigo") String codigo,
            @Param("status") StatusUsuario status
    );

    /**
     * Busca usuário por ID (uso interno seguro)
     */
    @Query("""
        SELECT u FROM Usuario u
        JOIN FETCH u.carteira c
        WHERE u.id = :id
          AND u.status = :status
    """)
    Optional<Usuario> findByIdAtivo(
            @Param("id") Long id,
            @Param("status") StatusUsuario status
    );

    /**
     * Apenas para validação (não usar como chave de negócio)
     */
    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    /**
     * Permite login pelo código da carteira ou pelo e-mail.
     */
    @Query("""
        SELECT u FROM Usuario u
        JOIN FETCH u.carteira c
        WHERE (c.codigoCarteira = :login OR u.email = :login)
          AND u.status = :status
    """)
    Optional<Usuario> findByLogin(
            @Param("login") String login,
            @Param("status") StatusUsuario status
    );
}
