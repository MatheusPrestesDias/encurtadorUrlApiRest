package br.com.dias.encurtadorurl.repository;

import br.com.dias.encurtadorurl.entity.UrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<UrlEntity, Long> {

    Optional<UrlEntity> findByShortCode(String shortCode);

    void deleteByShortCode(String shortCode);
}
