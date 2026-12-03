package br.com.amapadigital.gerenciador.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record VideoPublicitarioRequest(@NotNull LocalDate data, @NotBlank @Size(max=250) String titulo, @NotNull @Size(max=250) String src, @NotNull @Size(max=250) String link, @NotNull @Size(max=250) String imagem, @NotNull @Min(0) Integer disposicao, @NotNull @Size(max=250) String video) {}
