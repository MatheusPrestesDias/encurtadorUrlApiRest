package br.com.dias.encurtadorurl.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.URL;


@Data
public class UrlRequestDTO {

    @NotBlank
    @URL
    private String originalUrl;
}
