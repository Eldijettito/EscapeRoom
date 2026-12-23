package src;
import java.util.Scanner;

public class EnigmeBibliotheque extends Enigme {

    public EnigmeBibliotheque(Chronometre chrono, Scanner scanner) {
        super("La Bibliothèque", chrono, scanner);
    }

    @Override
    public void jouer() {
        boolean reussite = false;
        System.out.println("Vous décidez de fouiller la cave, vous tombez sur une grande porte en bois ...");
        System.out.println("Vous entrez dans une bibliothèque sombre remplie de vieux grimoires poussiéreux.");
        System.out.println("Sur la table, les tranches de livres affichent une opération : (C - XLIV) / VII - XL / VIII = ?");
        System.out.println("Indice : XL = 40 et C = 100");
        System.out.println("XLV = 40 + 5 = 45");

        while (!reussite) {
            System.out.print("Entrez votre réponse : ");
            String reponse = scanner.nextLine().trim();

            // On suppose que la bonne réponse est 3 (d'après le calcul VIII / II - I)
            if (reponse.equals("3")) {
                Affichage.reussite("Clic ! Un tiroir secret s'ouvre dans le bois de la bibliothèque !\n" +
                                   "À l'intérieur, vous découvrez le chiffre de l'indice : [ 5 ] et une petite clé rouillée.");
                reussite = true;
            } else {
                Affichage.echec("Ce n'est pas la bonne réponse. Le mécanisme reste verrouillé, réessayez.");
            }
        }
    }
}