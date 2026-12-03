package br.com.amapadigital.gerenciador.dto;
import jakarta.validation.constraints.*;
public record ArticulistaRequest(@NotBlank @Size(max=255) String nomeArticulista, @Size(max=255) @Pattern(regexp="[a-z0-9_-]*") String paginaArticulista, @Size(max=100000) String dadosArticulista, @Size(max=255) String fotoArticulista, @Size(max=255) String facebook, @Size(max=255) String twitter, @Size(max=255) String google, @Size(max=255) String instagram) {}
