package br.com.amapadigital.gerenciador.dto;
import jakarta.validation.constraints.*;
public record EditoriaRequest(@NotBlank @Size(max=100) String nome,
    @Size(max=120) @Pattern(regexp="[a-z0-9]+(?:-[a-z0-9]+)*") String slug,
    @Size(max=1000) String descricao,Boolean ativa) {}
