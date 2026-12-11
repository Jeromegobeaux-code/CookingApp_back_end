package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "Recipes")
@NoArgsConstructor
@Getter @Setter @EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Recipe {


    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id")
    private User author;

    @Column(nullable = false, length = 150)
    private String title;

    private int preparationTime;
    private int cookingTime;

    @Column(length = 2000)
    private String description;

    @ManyToMany
    @JoinTable(name = "recipe_tag",
            joinColumns = @JoinColumn(name = "recipe_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<RecipeTags> tags = new HashSet<>();

    @Column(nullable = false)
    int servings = 1;

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<RecipeStep> steps = new ArrayList<>();

    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RecipeIngredient> ingredients = new ArrayList<>();

    public Recipe(String title,User author,String description,int preparationTime,int cookingTime, int servings)
    {
        this.title = title;
        this.author = author;
        this.description = description;
        this.preparationTime = preparationTime;
        this.cookingTime = cookingTime;
        this.servings = servings;
    }

    //private boolean isPublic;

    public void addStep(RecipeStep step) {
        step.setRecipe(this);
        steps.add(step);
    }

    public void addIngredient(RecipeIngredient line) {
        line.setRecipe(this);
        ingredients.add(line);
    }



}
