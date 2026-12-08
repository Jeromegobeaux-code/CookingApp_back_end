package jgobeaux.cookingapp_back_end.repositories;

import jgobeaux.cookingapp_back_end.entities.RefreshToken;
import jgobeaux.cookingapp_back_end.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByJti(String jti);

    void  deleteByUser(User user);

    void deleteByExpiresAtBefore(Instant now);

}