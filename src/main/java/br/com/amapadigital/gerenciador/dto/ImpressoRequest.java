package br.com.amapadigital.gerenciador.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record ImpressoRequest(@NotNull LocalDate data, @NotBlank @Size(max=250) String titulo, @NotBlank @Size(max=50000) String texto, @NotBlank @Size(max=150) String imagem, @NotBlank @Size(max=150) String pdf, @NotNull @Min(0) Integer tipo) {}
