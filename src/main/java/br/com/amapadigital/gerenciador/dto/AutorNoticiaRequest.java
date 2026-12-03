package br.com.amapadigital.gerenciador.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record AutorNoticiaRequest(@NotBlank @Size(max=180) String nome, @Size(max=180) @Pattern(regexp="[a-z0-9]+(?:-[a-z0-9]+)*") String slug, @Size(max=50000) String descricao, @Size(max=255) String foto, @Size(max=255) String facebook, @Size(max=255) String twitter, @Size(max=255) String instagram, @Size(max=255) String linkedin, @Size(max=255) String site, @NotNull Boolean ativo) {}
