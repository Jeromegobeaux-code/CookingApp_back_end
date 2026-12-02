package jgobeaux.cookingapp_back_end.services.impl;

import jgobeaux.cookingapp_back_end.entities.User;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.repositories.UserRepository;
import jgobeaux.cookingapp_back_end.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private  final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User Login(String UserName, String Password) {

        User user = userRepository.findByUsername(UserName).orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        if (!passwordEncoder.matches(Password, user.getPassword()))
        {
            throw new IllegalArgumentException("Wrong password");
        }

        return  user;

    }

    @Override
    public User Register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent())
        {
            throw new  IllegalArgumentException("Username already exists");
        }
        if (userRepository.findByEmail(user.getMail()).isPresent()){
            throw new   IllegalArgumentException("Mail already in use");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setUserRole(UserRole.user);

        return userRepository.save(user);
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("User with " + username + "not found"));
    }
}
