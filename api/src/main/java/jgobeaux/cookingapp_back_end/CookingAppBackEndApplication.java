package jgobeaux.cookingapp_back_end;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class CookingAppBackEndApplication {

    public static void main(String[] args) {
        SpringApplication.run(CookingAppBackEndApplication.class, args);
    }

    //TODO : finir services et controller pour envoyer ingredients au front + liste de shopping


    //TODO : faire liste de course : id ingrédients et quantié a acheter, pouvoir obtenir la liste, ajouter modifer et eleiminer element
    //TODO : quand plannifier nouveau plat, check quantité des ingrédients dans pantry, si manque, ajout sur liste de course (un bouton front qui demande l'ajout des produits manquants ?)


    //TODO : derniers test des features sur swagger
    //TODO : demander claude de faire un front basique pour tester chaque features

    //TODO : préparer présentation et données utilisées pour DEMO
}
