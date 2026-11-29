package jgobeaux.cookingapp_back_end.services.impl;

import jgobeaux.cookingapp_back_end.entities.User;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.repositories.UserRepository;
import jgobeaux.cookingapp_back_end.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private  final UserRepository userRepository;

    @Override
    public User Login(String UserName, String Password) {

        User user = userRepository.findByUsername(UserName).orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        if (Password != user.getPassword())
        {
            throw new IllegalArgumentException("Wrong password");
        }

        return  user;

    }

    @Override
    public User Register(String UserName, String Password, String Mail) {
        if (userRepository.findByUsername(UserName).isPresent())
        {
            throw new  IllegalArgumentException("Username already exists");
        }
        if (userRepository.findByEmail(Mail).isPresent()){
            throw new   IllegalArgumentException("Mail already in use");
        }

        User user = new User(UserRole.user,UserName,Password,Mail);

        //TODO : create password encoder for security

        return userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("User with " + username + "not found"));
    }
}
