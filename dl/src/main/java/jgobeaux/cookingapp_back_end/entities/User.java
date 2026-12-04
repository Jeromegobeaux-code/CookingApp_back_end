package jgobeaux.cookingapp_back_end.entities;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "AppUser")
@Getter
@ToString(exclude = "password")
@NoArgsConstructor(access = AccessLevel.PROTECTED) // obligatoire pour JPA/Hibernate
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false, unique = true, length = 200)
    private String username;

    @Enumerated(EnumType.STRING)
    @Setter
    @Column(nullable = false, length = 200)
    private UserRole userRole;

    @Setter
    @Column(nullable = false, length = 200)
    private String password;

    @Setter
    @Column(nullable = false, unique = true, length = 200)
    private String mail;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public User(UserRole role, String username, String password, String mail) {
        this.userRole = role;
        this.username = username;
        this.password = password;
        this.mail = mail;
    }

    public User(String username, String password, String mail) {
        this(UserRole.user, username, password, mail);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(userRole.name()));
    }

    // Une entité JPA doit comparer ses instances par identité (id), pas par tous ses champs
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User other)) return false;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
