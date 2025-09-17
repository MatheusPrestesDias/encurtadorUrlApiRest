package br.com.dias.encurtadorurl.controller;

import br.com.dias.encurtadorurl.dto.UrlRequestDTO;
import br.com.dias.encurtadorurl.dto.UrlResponseDTO;
import br.com.dias.encurtadorurl.service.UrlService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@Tag(name = "URL Shortener API", description = "Endpoints para gerenciamento de URLs")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @Operation(summary = "Cria uma nova URL curta", description = "Recebe uma URL longa e a converte em um código curto único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "URL encurtada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida (ex: URL mal formatada ou vazia)")
    })
    @PostMapping("/shorten")
    public ResponseEntity<UrlResponseDTO> shortenUrl(@RequestBody @Valid UrlRequestDTO request) {
        UrlResponseDTO response = urlService.shortenUrl(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Redireciona para a URL original", description = "Recebe um código curto e redireciona o cliente para a URL original correspondente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "302", description = "Redirecionamento bem-sucedido"),
            @ApiResponse(responseCode = "404", description = "Código curto não encontrado")
    })
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode) {
        String originalUrl = urlService.getOriginalUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }

    @Operation(summary = "Retorna a URL original a partir do código encurtado", description = "Recebe um código curto e retorna a URL original correspondente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "URL original retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Código curto não encontrado")
    })
    @GetMapping("/original/{shortCode}")
    public ResponseEntity<UrlRequestDTO> getOriginalUrl(@PathVariable String shortCode) {
        String originalUrl = urlService.getOriginalUrl(shortCode);
        UrlRequestDTO response = new UrlRequestDTO();
        response.setOriginalUrl(originalUrl);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deleta uma URL encurtada", description = "Recebe um código curto e remove a URL correspondente do sistema e do cache.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "URL deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Código curto não encontrado")
    })
    @DeleteMapping("/{shortCode}")
    public ResponseEntity<Void> deleteUrl(@PathVariable String shortCode) {
        urlService.deleteByShortCode(shortCode);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Gera um QR Code para uma URL encurtada", description = "Recebe um código curto e retorna uma imagem PNG do QR Code correspondente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "QR Code gerado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Código curto não encontrado")
    })
    @GetMapping(value = "/{shortCode}/qrcode", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> getQrCode(@PathVariable String shortCode) {
        byte[] qrCodeImage = urlService.generateQrCodeImage(shortCode);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(qrCodeImage);
    }
}
