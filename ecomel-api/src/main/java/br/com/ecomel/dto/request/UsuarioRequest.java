package br.com.ecomel.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para criação e edição de usuários.
 * O e-mail é opcional.
 */
public record UsuarioRequest(
    @NotBlank(message = "O nome é obrigatório") 
    String nome,

    @Email(message = "E-mail inválido")
    String email,

    @NotBlank(message = "A senha é obrigatória")
    String senha
) {}
