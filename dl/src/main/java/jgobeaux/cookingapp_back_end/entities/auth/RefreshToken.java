package jgobeaux.cookingapp_back_end.entities.auth;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@Getter
@NoArgsConstructor
public class RefreshToken {

   @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @Column(nullable = false,unique = true,length = 36)
   private String jti;

   @ManyToOne(fetch = FetchType.LAZY, optional = false)
   @OnDelete(action = OnDeleteAction.CASCADE)
   private User user;

   @Column(nullable = false)
   private Instant expiresAt;

   public RefreshToken(String jti, User user, Instant expiryDate)
   {
       this.jti = jti;
       this.user = user;
       this.expiresAt = expiryDate;
   }

}
