package jgobeaux.cookingapp_back_end.services;

import jgobeaux.cookingapp_back_end.entities.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {

    User Login(String UserName, String Password);
    User Register(String UserName,String Password, String Mail);

}
