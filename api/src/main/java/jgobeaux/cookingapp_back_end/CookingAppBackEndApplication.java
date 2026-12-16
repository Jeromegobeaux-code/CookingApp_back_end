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

    //MATIN
    //TODO : finir services et controller pour envoyer ingredients au front
    //TODO : corriger SEED et reboot DB -> délégué à une IA (chat au lieu de claude pour éconimser token cluade ?)
    //TODO : finir systeme de pantry : obtenir aliements, en ajouter, en supprimer et en changer quantité


    //APREM
    //TODO : faire liste de course : id ingrédients et quantié a acheter, pouvoir obtenir la liste, ajouter modifer et eleiminer element
    //TODO : quand plannifier nouveau plat, check quantité des ingrédients dans pantry, si manque, ajout sur liste de course (un bouton front qui demande l'ajout des produits manquants ?)


    //JEUDI
    //TODO : derniers test des features sur swagger
    //TODO : demander claude de faire un front basique pour tester chaque features

    //VENDREDI :
    //TODO : préparer présentation et données utilisées pour DEMO
}
