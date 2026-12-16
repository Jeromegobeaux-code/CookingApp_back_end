package jgobeaux.cookingapp_back_end.services.auth.impl;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.exceptions.authExceptions.InvalidCredentialsException;
import jgobeaux.cookingapp_back_end.exceptions.authExceptions.UserAlreadyExistsException;
import jgobeaux.cookingapp_back_end.repositories.auth.UserRepository;
import jgobeaux.cookingapp_back_end.services.auth.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User Login(String userName, String password) {

        User user = userRepository.findByUsername(userName)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        return user;
    }

    @Override
    public User Register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            log.warn("Registration attemp with exisitng username {}", user.getUsername());
            throw new UserAlreadyExistsException("username");
        }
        if (userRepository.findByMail(user.getMail().trim().toLowerCase()).isPresent()) {
            log.warn("Registration attempt with existing mail {}", user.getMail().trim().toLowerCase());
            throw new UserAlreadyExistsException("mail");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setUserRole(UserRole.user);
        user.setPassword(user.getPassword().trim().toLowerCase());

        return userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User " + username + " not found"));
    }
}
