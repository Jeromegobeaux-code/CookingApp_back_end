package jgobeaux.cookingapp_back_end.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "Recipes")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Data
public class Recipe {

    //TODO : établir relation oneToMany avec l'user pour authorID + Faire les étapes + Faire la liste d'ingrédients (table avec ingrédient ID, RecipID et quantity)

    @Id
    Long id;

    Long authorId;

    String name;

    String description;



}
