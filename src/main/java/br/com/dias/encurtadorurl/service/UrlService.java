package br.com.dias.encurtadorurl.service;

import br.com.dias.encurtadorurl.dto.UrlRequestDTO;
import br.com.dias.encurtadorurl.dto.UrlResponseDTO;
import br.com.dias.encurtadorurl.entity.UrlEntity;
import br.com.dias.encurtadorurl.exception.UrlNotFoundException;
import br.com.dias.encurtadorurl.repository.UrlRepository;
import br.com.dias.encurtadorurl.utils.CodeGenerator;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class UrlService {

    private final UrlRepository urlRepository;
    private final String baseUrl;

    public UrlService(UrlRepository urlRepository, @Value("${app.base-url}") String baseUrl) {
        this.urlRepository = urlRepository;
        this.baseUrl = baseUrl;
    }

    public UrlResponseDTO shortenUrl(UrlRequestDTO request) {
        String shortCode;
        do {
            shortCode = CodeGenerator.generateShortCode(6);
        } while (urlRepository.findByShortCode(shortCode).isPresent());

        UrlEntity urlEntity = new UrlEntity();
        urlEntity.setOriginalUrl(request.getOriginalUrl());
        urlEntity.setShortCode(shortCode);
        urlRepository.save(urlEntity);

        String shortUrl = baseUrl + shortCode;
        return new UrlResponseDTO(shortUrl);
    }

    @Cacheable("urlCache")
    public String getOriginalUrl(String shortCode) {
        UrlEntity urlEntity = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("URL não encontrada para o código: " + shortCode));
        return urlEntity.getOriginalUrl();
    }

    @Transactional
    @CacheEvict(value = "urlCache", key = "#shortCode")
    public void deleteByShortCode(String shortCode) {
        if (urlRepository.findByShortCode(shortCode).isEmpty()) {
            throw new UrlNotFoundException("URL não encontrada para o código: " + shortCode);
        }
        urlRepository.deleteByShortCode(shortCode);
    }

    public byte[] generateQrCodeImage(String shortCode) {
        if (urlRepository.findByShortCode(shortCode).isEmpty()) {
            throw new UrlNotFoundException("URL não encontrada para o código: " + shortCode);
        }

        String url = baseUrl + shortCode;
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            var bitMatrix = qrCodeWriter.encode(url, BarcodeFormat.QR_CODE, 200, 200);

            ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);

            return pngOutputStream.toByteArray();
        } catch (WriterException | IOException e) {
            throw new RuntimeException("Não foi possível gerar o QR Code.", e);
        }
    }

}
