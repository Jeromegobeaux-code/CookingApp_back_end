package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Table(name = "tags")
public class RecipeTag {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Setter
    @Column(unique = true)
    String name;

    public RecipeTag(String name)
    {
        this.name=name;
    }

}
