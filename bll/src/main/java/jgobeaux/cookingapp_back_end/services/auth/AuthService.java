package jgobeaux.cookingapp_back_end.services.auth;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {

    User Login(String UserName, String Password);
    User Register(User user);

}
