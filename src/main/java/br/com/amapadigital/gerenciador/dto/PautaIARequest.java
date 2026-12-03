package br.com.amapadigital.gerenciador.dto;
import jakarta.validation.constraints.Size;
public record PautaIARequest(@Size(max=255) String remetente,@Size(max=50000) String assunto,@Size(max=1000000) String corpoOriginal,@Size(max=255) String imagemAnexo){}
