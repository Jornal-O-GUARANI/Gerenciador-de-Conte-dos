package br.com.amapadigital.gerenciador.dto;
import jakarta.validation.constraints.*;
public record ArtigoRequest(@NotBlank @Size(max=255) String tituloArtigo, @NotNull @Positive Long idArticulista, @NotBlank @Size(max=1000000) String textoArtigo, @Size(max=255) String fotoArtigo) {}
