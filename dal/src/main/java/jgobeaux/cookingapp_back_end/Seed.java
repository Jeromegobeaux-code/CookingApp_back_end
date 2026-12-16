package jgobeaux.cookingapp_back_end;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.entities.recipes.*;
import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.repositories.auth.UserRepository;
import jgobeaux.cookingapp_back_end.repositories.ingredients.IngredientsCategoryRepository;
import jgobeaux.cookingapp_back_end.repositories.ingredients.IngredientsRepository;
import jgobeaux.cookingapp_back_end.repositories.pantry.PantryItemRepository;
import jgobeaux.cookingapp_back_end.repositories.recipes.RecipeRepository;
import jgobeaux.cookingapp_back_end.repositories.recipes.RecipeTagsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class Seed implements CommandLineRunner {

    private final IngredientsCategoryRepository categoryRepository;
    private final IngredientsRepository ingredientsRepository;
    private final RecipeRepository recipeRepository;
    private final RecipeTagsRepository tagsRepository;
    private final PantryItemRepository pantryRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        Map<String, Ingredient> ingredients = seedIngredients();
        Map<String, RecipeTag> tags = seedTags();

        User tester = seedUser(UserRole.user, "jerome", "placeholder1@mail.com");
        seedUser(UserRole.admin, "admin", "placeholder2@mail.com");

        seedRecipes(tester, ingredients, tags);
        seedPantry(tester, ingredients);
    }

    // ---------------------------------------------------------------- utilisateurs

    private User seedUser(UserRole role, String username, String mail) {
        return userRepository.findByUsername(username)
                .orElseGet(() -> userRepository.save(
                        new User(role, username, passwordEncoder.encode("test1234"), mail)));
    }

    // ---------------------------------------------------------------- ingrédients

    /** Format : "Nom:unité" avec g = gr, m = ml, p = pieces, c = teaSpoon, s = tableSpoon. */
    private Map<String, Ingredient> seedIngredients() {
        Map<String, Ingredient> existing = ingredientsRepository.findAll().stream()
                .collect(Collectors.toMap(Ingredient::getName, Function.identity()));

        category(existing, "Fruits",
                "Pomme:p", "Banane:p", "Citron:p", "Orange:p", "Poire:p", "Fraise:g", "Kiwi:p");
        category(existing, "Légumes",
                "Tomate:p", "Oignon:p", "Ail (gousse):p", "Carotte:p", "Courgette:p", "Poivron:p",
                "Pomme de terre:g", "Champignon:g", "Épinards frais:g", "Salade:p");
        category(existing, "Herbes aromatiques",
                "Basilic:g", "Persil:g", "Ciboulette:g", "Coriandre:g", "Thym:c", "Romarin:c");
        category(existing, "Épices et assaisonnements",
                "Sel:c", "Poivre:c", "Paprika:c", "Cumin:c", "Curry:c", "Cannelle:c", "Muscade:c");
        category(existing, "Viandes et charcuterie",
                "Blanc de poulet:g", "Bœuf haché:g", "Filet de porc:g", "Lardons:g", "Jambon cuit:g", "Saucisse:p");
        category(existing, "Poissons et fruits de mer",
                "Saumon:g", "Cabillaud:g", "Crevettes:g", "Moules:g", "Truite:g");
        category(existing, "Produits laitiers et œufs",
                "Œuf:p", "Lait:m", "Beurre:g", "Crème fraîche:m", "Yaourt nature:g",
                "Parmesan:g", "Mozzarella:g", "Emmental râpé:g");
        category(existing, "Féculents et céréales",
                "Spaghetti:g", "Penne:g", "Riz:g", "Semoule:g", "Quinoa:g", "Pain:g", "Flocons d'avoine:g");
        category(existing, "Légumineuses",
                "Lentilles vertes:g", "Lentilles corail:g", "Pois chiches secs:g", "Haricots rouges secs:g", "Pois cassés:g");
        category(existing, "Condiments et sauces",
                "Huile d'olive:s", "Huile de tournesol:s", "Vinaigre:s", "Moutarde:s",
                "Sauce soja:s", "Mayonnaise:s", "Ketchup:s");
        category(existing, "Sucres et produits sucrés",
                "Sucre:g", "Sucre glace:g", "Cassonade:g", "Miel:s", "Confiture:g", "Sirop d'érable:s");
        category(existing, "Patisserie et boulangerie",
                "Farine:g", "Levure chimique:c", "Levure boulangère:g", "Chocolat noir:g",
                "Cacao en poudre:g", "Extrait de vanille:c", "Pâte feuilletée:p");
        category(existing, "Fruits sec et oléagineux",
                "Amandes:g", "Noix:g", "Noisettes:g", "Raisins secs:g", "Pignons de pin:g");
        category(existing, "Conserves et bocaux",
                "Tomates concassées:g", "Concentré de tomate:s", "Thon en boîte:g",
                "Maïs en boîte:g", "Lait de coco:m", "Olives:g");
        category(existing, "Surgelés",
                "Petits pois surgelés:g", "Haricots verts surgelés:g", "Épinards surgelés:g",
                "Frites surgelées:g", "Fruits rouges surgelés:g");
        category(existing, "Boissons et alcools",
                "Eau:m", "Jus d'orange:m", "Vin blanc:m", "Vin rouge:m", "Bière:m", "Bouillon de légumes:m");

        return existing;
    }

    private void category(Map<String, Ingredient> existing, String categoryName, String... specs) {
        IngredientCategory category = categoryRepository.findByName(categoryName);
        if (category == null) {
            category = categoryRepository.save(new IngredientCategory(categoryName));
        }

        for (String spec : specs) {
            String[] parts = spec.split(":");
            if (existing.containsKey(parts[0])) continue;

            Ingredient ingredient = new Ingredient(parts[0], category);
            ingredient.setUnit(switch (parts[1]) {
                case "g" -> MeasurementUnit.gr;
                case "m" -> MeasurementUnit.ml;
                case "p" -> MeasurementUnit.pieces;
                case "c" -> MeasurementUnit.teaSpoon;
                case "s" -> MeasurementUnit.tableSpoon;
                default -> throw new IllegalStateException("Unité inconnue : " + spec);
            });
            existing.put(parts[0], ingredientsRepository.save(ingredient));
        }
    }

    // ---------------------------------------------------------------- tags

    private Map<String, RecipeTag> seedTags() {
        Map<String, RecipeTag> tags = tagsRepository.findAll().stream()
                .collect(Collectors.toMap(RecipeTag::getName, Function.identity()));

        for (String name : List.of("Vegan", "Végétarien", "Sans lactose")) {
            tags.computeIfAbsent(name, n -> tagsRepository.save(new RecipeTag(n)));
        }
        return tags;
    }

    // ---------------------------------------------------------------- recettes

    private void seedRecipes(User author, Map<String, Ingredient> ing, Map<String, RecipeTag> tags) {
        Set<String> titles = recipeRepository.findAll().stream()
                .map(Recipe::getTitle)
                .collect(Collectors.toSet());

        // Recette 1 : réalisable avec le garde-manger de tester
        if (!titles.contains("Spaghetti à la tomate et au basilic")) {
            Recipe pasta = new Recipe("Spaghetti à la tomate et au basilic", author,
                    "Un plat de pâtes simple et rapide.", 10, 20, 2);
            pasta.getTags().add(tags.get("Végétarien"));
            pasta.getTags().add(tags.get("Vegan"));
            pasta.getTags().add(tags.get("Sans lactose"));

            line(pasta, ing, "Spaghetti", "200");
            line(pasta, ing, "Tomates concassées", "400");
            line(pasta, ing, "Oignon", "1");
            line(pasta, ing, "Ail (gousse)", "2");
            line(pasta, ing, "Huile d'olive", "2");
            line(pasta, ing, "Basilic", "10");
            line(pasta, ing, "Sel", "1");

            steps(pasta,
                    "Émincer l'oignon et l'ail.",
                    "Les faire revenir dans l'huile d'olive.",
                    "Ajouter les tomates et le sel, laisser mijoter 15 minutes.",
                    "Cuire les spaghetti, les égoutter, mélanger avec la sauce et le basilic.");
            recipeRepository.save(pasta);
        }

        // Recette 2 : il manque volontairement des ingrédients (test des pénuries)
        if (!titles.contains("Curry de poulet au lait de coco")) {
            Recipe curry = new Recipe("Curry de poulet au lait de coco", author,
                    "Un curry doux servi avec du riz.", 15, 30, 4);

            line(curry, ing, "Blanc de poulet", "600");
            line(curry, ing, "Lait de coco", "400");
            line(curry, ing, "Riz", "300");
            line(curry, ing, "Oignon", "2");
            line(curry, ing, "Curry", "3");
            line(curry, ing, "Huile de tournesol", "1");

            steps(curry,
                    "Couper le poulet en morceaux et émincer les oignons.",
                    "Faire dorer les oignons puis le poulet dans l'huile.",
                    "Ajouter le curry et le lait de coco, laisser mijoter 20 minutes.",
                    "Cuire le riz et servir avec le curry.");
            recipeRepository.save(curry);
        }
    }

    private void line(Recipe recipe, Map<String, Ingredient> ing, String name, String quantity) {
        RecipeIngredient line = new RecipeIngredient();
        line.setIngredient(Objects.requireNonNull(ing.get(name), "Ingrédient absent du seed : " + name));
        line.setQuantity(new BigDecimal(quantity));
        recipe.addIngredient(line);
    }

    private void steps(Recipe recipe, String... instructions) {
        for (int i = 0; i < instructions.length; i++) {
            recipe.addStep(new RecipeStep(i + 1, instructions[i], recipe));
        }
    }

    // ---------------------------------------------------------------- garde-manger

    private void seedPantry(User owner, Map<String, Ingredient> ing) {
        // Tout pour les spaghetti (avec une marge)
        stock(owner, ing, "Spaghetti", "500", 365);
        stock(owner, ing, "Tomates concassées", "800", 365);
        stock(owner, ing, "Oignon", "3", 20);   // 3 oignons : suffisant aussi pour le curry
        stock(owner, ing, "Ail (gousse)", "6", 30);
        stock(owner, ing, "Huile d'olive", "20", 365);
        stock(owner, ing, "Basilic", "20", 5);
        stock(owner, ing, "Sel", "50", 730);
        // Curry : riz suffisant, curry insuffisant ; poulet, lait de coco et huile de tournesol absents
        stock(owner, ing, "Riz", "1000", 365);
        stock(owner, ing, "Curry", "1", 365);
    }

    private void stock(User owner, Map<String, Ingredient> ing, String name, String quantity, int days) {
        Ingredient ingredient = Objects.requireNonNull(ing.get(name), "Ingrédient absent du seed : " + name);
        if (pantryRepository.existsByUserIdAndIngredientId(owner.getId(), ingredient.getId())) return;

        pantryRepository.save(new PantryItem(ingredient, owner, new BigDecimal(quantity),
                LocalDate.now().plusDays(days)));
    }
}
