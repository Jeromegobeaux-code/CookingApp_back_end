package jgobeaux.cookingapp_back_end.services.impl;

import jgobeaux.cookingapp_back_end.entities.User;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.exceptions.UserAlreadyExistsException;
import jgobeaux.cookingapp_back_end.repositories.UserRepository;
import jgobeaux.cookingapp_back_end.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User Login(String userName, String password) {
        // Même message pour "utilisateur inconnu" et "mauvais mot de passe" : on ne révèle pas quels comptes existent
        User user = userRepository.findByUsername(userName)
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        return user;
    }

    @Override
    public User Register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException("Username already exists");
        }
        if (userRepository.findByMail(user.getMail()).isPresent()) {
            throw new UserAlreadyExistsException("Mail already in use");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setUserRole(UserRole.user);

        return userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User " + username + " not found"));
    }
}
