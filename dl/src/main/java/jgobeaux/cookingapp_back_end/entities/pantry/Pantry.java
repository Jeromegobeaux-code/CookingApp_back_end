package jgobeaux.cookingapp_back_end.entities.pantry;


import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor
@Getter @EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Pantry {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(unique=true)
    User owner;

    @ManyToMany
    List<PantryItem> stock;

    public Pantry(User owner) {
        this.owner = owner;
    }

    void addToStock()
    {

    }

    void clearStock()
    {

    }
}
