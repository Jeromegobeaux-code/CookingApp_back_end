package jgobeaux.cookingapp_back_end.repositories.auth;


import jgobeaux.cookingapp_back_end.entities.auth.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByMail(String mail);

    boolean existsByUsername(String username);
    boolean existsByMail(String mail);

}
