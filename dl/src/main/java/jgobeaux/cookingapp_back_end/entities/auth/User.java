package jgobeaux.cookingapp_back_end.entities.auth;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "AppUser")
@Getter
@NoArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User implements UserDetails {


    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Enumerated(EnumType.STRING)
    @Setter
    @Column(nullable = false, length = 200)
    private UserRole userRole;

    @Setter @ToString.Exclude
    @Column(nullable = false)
    private String password;

    @Setter
    @Column(nullable = false, unique = true, length = 200)
    private String mail;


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
        return List.of(new SimpleGrantedAuthority("ROLE_"+ userRole.name().toUpperCase()));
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
