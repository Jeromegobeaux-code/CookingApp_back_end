package jgobeaux.cookingapp_back_end.entities;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import javax.management.relation.Role;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Entity @Table(name = "AppUser")
@Getter @ToString(exclude = "password") @EqualsAndHashCode
public class User implements UserDetails {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter @Column(nullable = false, length = 200)
    private String username;

    @Enumerated(EnumType.STRING)
    @Setter @Column(nullable = false, length = 200)
    private UserRole userRole;

    @Setter
    @Column(nullable = false, length = 200)
    private String password;

    @Setter
    @Column(nullable = false, length = 200)
    private String Mail;

    private final Date CreatedAt;

    public User(UserRole role, String username, String password, String Mail) {

        this.userRole = role;
        this.username = username;
        this.password = password;
        this.Mail = Mail;
        this.CreatedAt = new Date();

    }

    public User(String username, String password, String Mail) {

        this.userRole = UserRole.user;
        this.username = username;
        this.password = password;
        this.Mail = Mail;
        this.CreatedAt = new Date();

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority(userRole.name())
        );
    }
}
