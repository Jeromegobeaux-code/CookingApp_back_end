package jgobeaux.cookingapp_back_end;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.IngredientCategories;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredients;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeTags;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class Seed implements CommandLineRunner {

    private final IngredientsCategoryRepository ingredientsCategoryRepository;
    private final RecipeRepository recipeRepository;
    private final RecipeTagsRepository recipeTagsRepository;
    private final IngredientsRepository  ingredientsRepository;

    private final PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {

        if(userRepository.count()==0)
        {
            User user = new User(UserRole.user,"tester",passwordEncoder.encode("test1234"),"placeholder1@mail.com");
            User admin = new User(UserRole.admin,"admin",passwordEncoder.encode("test1234"),"placeholder2@mail.com");
        }

        if(ingredientsCategoryRepository.count()==0){

            List<IngredientCategories> categories = List.of
                    (
                           new IngredientCategories
                                   (
                                       "Fruits"
                                   ),
                            new IngredientCategories
                                   (
                                           "Légumes"
                                   ),
                            new IngredientCategories
                                   (
                                           "Herbes aromatiques"
                                   ),
                            new IngredientCategories
                                   (
                                           "Épices et assaisonnements"
                                   ),
                            new IngredientCategories
                                   (
                                        "Viandes et charcuterie"
                                   ),
                            new IngredientCategories
                                   (
                                        "Poissons et fruits de mer"
                                   ),
                            new IngredientCategories
                                   (
                                        "Poissons et fruits de mer"
                                   ),
                            new IngredientCategories
                                   (
                                        "Produits laitiers et œufs"
                                   ),
                            new IngredientCategories
                                   (
                                        "Féculents et céréales"
                                   ),
                            new IngredientCategories
                                   (
                                        "Légumineuses"
                                   ),
                            new IngredientCategories
                                   (
                                        "Condiments et sauces"
                                   ),
                            new IngredientCategories
                                   (
                                        "Sucres et produits sucrés"
                                   ),
                            new IngredientCategories
                                   (
                                        "Patisserie et boulangerie"
                                   ),
                            new IngredientCategories
                                   (
                                        "Fruits sec et oléagineux"
                                   ),
                            new IngredientCategories
                                   (
                                        "Conserves et bocaux"
                                   ),
                            new IngredientCategories
                                   (
                                        "Surgelés"
                                   ),
                            new IngredientCategories
                                   (
                                        "Boissons et alcools"
                                   )
                    );

            ingredientsCategoryRepository.saveAll(categories);

        }

        if(ingredientsRepository.count()==0)
        {
            ingredientsRepository.saveAll(MultipleIngredients(List.of("Pomme", "Banane", "Citron", "Orange", "Fraise", "Avocat"),ingredientsCategoryRepository.findByName("Fruits")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Oignon", "Ail", "Échalote", "Carotte", "Pomme de terre", "Tomate", "Courgette", "Aubergine",
                "Poivron rouge", "Champignon de Paris", "Poireau", "Brocoli", "Épinards", "Salade verte", "Concombre"),ingredientsCategoryRepository.findByName("Légumes")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Persil", "Basilic", "Ciboulette", "Coriandre", "Thym", "Laurier"),ingredientsCategoryRepository.findByName("Herbes aromatiques")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Sel", "Poivre noir", "Paprika", "Cumin", "Curcuma", "Cannelle", "Curry", "Gingembre"),ingredientsCategoryRepository.findByName("Épices et assaisonnements")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Blanc de poulet", "Cuisse de poulet", "Bœuf haché", "Filet de porc", "Lardons", "Jambon blanc"),ingredientsCategoryRepository.findByName("Viandes et charcuterie")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Saumon", "Cabillaud", "Crevettes", "Moules"),ingredientsCategoryRepository.findByName("Poissons et fruits de mer")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Œuf", "Lait", "Beurre", "Crème fraîche", "Crème liquide", "Emmental râpé", "Mozzarella", "Parmesan", "Yaourt nature"),ingredientsCategoryRepository.findByName("Produits laitiers et œufs")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Riz", "Spaghetti", "Penne", "Semoule", "Boulgour", "Quinoa", "Flocons d'avoine", "Pain"),ingredientsCategoryRepository.findByName("Féculents et céréales")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Lentilles vertes", "Lentilles corail", "Pois chiches", "Haricots rouges"),ingredientsCategoryRepository.findByName("Légumineuses")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Huile d'olive", "Huile de tournesol", "Huile de sésame"),ingredientsCategoryRepository.findByName("Huiles et matières grasses")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Moutarde", "Mayonnaise", "Sauce soja", "Vinaigre balsamique", "Concentré de tomate", "Bouillon de volaille", "Bouillon de légumes", "Pesto"),ingredientsCategoryRepository.findByName("Condiments et sauces")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Sucre", "Cassonade", "Miel", "Chocolat noir"),ingredientsCategoryRepository.findByName("Sucres et produits sucrés")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Farine de blé", "Levure chimique", "Levure de boulanger", "Maïzena", "Pâte feuilletée"),ingredientsCategoryRepository.findByName("Pâtisserie et boulangerie")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Amandes", "Noix", "Noisettes", "Raisins secs"),ingredientsCategoryRepository.findByName("Fruits secs et oléagineux")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of( "Tomates concassées", "Thon en boîte", "Maïs", "Lait de coco"),ingredientsCategoryRepository.findByName("Conserves et bocaux")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of("Petits pois surgelés", "Épinards surgelés", "Haricots verts surgelés", "Poêlée de légumes surgelée"),ingredientsCategoryRepository.findByName("Petits pois surgelés")));

            ingredientsRepository.saveAll(MultipleIngredients(List.of( "Vin blanc", "Vin rouge"),ingredientsCategoryRepository.findByName("Boissons et alcools")));

            System.out.println("BASE INGREDIENTS IN DB");
        }


        if(recipeTagsRepository.count()==0)
        {
            List<RecipeTags> tags = List.of(new RecipeTags("Vegan"),new RecipeTags("Végétarien"));

            recipeTagsRepository.saveAll(tags);
        }



    }

    public List<Ingredients> MultipleIngredients(List<String> _ingredients, IngredientCategories category)
    {
        List<Ingredients> ingredients = new ArrayList<>();
        for (String _ingredient : _ingredients)
        {
            ingredients.add(new Ingredients(_ingredient, category));
        }
        return ingredients;
    }

}
