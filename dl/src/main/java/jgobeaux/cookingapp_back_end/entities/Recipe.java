package jgobeaux.cookingapp_back_end.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Recipes")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Data
public class Recipe {

    //TODO : établir relation oneToMany avec l'user pour authorID + Faire les étapes + Faire la liste d'ingrédients (table avec ingrédient ID, RecipID et quantity)

    @Id
    Long id;

    @ManyToOne
    @JoinColumn(name = "author_id")
    User author;

    String name;

    String description;



}
