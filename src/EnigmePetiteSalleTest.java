package src;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.util.NoSuchElementException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
/**
 * Tests unitaires de l'énigme {@link EnigmePetiteSalle}.
 * <p>
 * Les saisies du joueur sont simulées en remplaçant {@code System.in}, et les
 * messages affichés sont récupérés en remplaçant {@code System.out}. Les tests
 * vérifient la bonne réponse, les mauvaises réponses et le cas où le joueur
 * n'a pas la petite clé rouillée.
 *
 * @author Bryann Levarlet
 */
class EnigmePetiteSalleTest {
   /**
     * Joue l'énigme en simulant une saisie au clavier et renvoie ce qui a été affiché.
     * <p>
     * Si l'énigme redemande une réponse alors qu'il n'y a plus de saisie
     * (cas d'une mauvaise réponse), l'exception {@link NoSuchElementException}
     * est attendue et ignorée. L'entrée et la sortie standard d'origine sont
     * toujours restaurées à la fin.
     *
     * @param saisie le texte tapé par le joueur (une seule ligne)
     * @return l'ensemble des messages affichés pendant l'énigme
     */
    private String jouerAvec(String saisie) {
        InputStream ancienneEntree = System.in;
        PrintStream ancienneSortie = System.out;
        ByteArrayOutputStream sortie = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream((saisie + "\n").getBytes()));
            System.setOut(new PrintStream(sortie, true));
            new EnigmePetiteSalle(null, new Scanner(System.in)).jouer();
        } catch (NoSuchElementException e) {
            // Normal : mauvaise réponse, l'énigme redemande et il n'y a plus de saisie.
        } finally {
            System.setIn(ancienneEntree);
            System.setOut(ancienneSortie);
        }
        return sortie.toString();
    }

     /**
     * Modifie par réflexion le champ {@code possedeCleRouillee} de l'énigme.
     * Ce champ est privé et statique, il n'est donc pas modifiable autrement.
     *
     * @param possede {@code true} pour donner la clé au joueur, {@code false} pour la lui retirer
     * @throws Exception si le champ est introuvable ou inaccessible
     */
    private void donnerLaCle(boolean possede) throws Exception {
        Field champ = EnigmePetiteSalle.class.getDeclaredField("possedeCleRouillee");
        champ.setAccessible(true);
        champ.setBoolean(null, possede);
    }
    /**
     * Vérifie que la réponse {@code 2} résout l'énigme : le mur pivote
     * et le chiffre {@code 5} est révélé.
     *
     * @throws Exception si la modification du champ par réflexion échoue
     */
    @Test
    void deux_est_la_bonne_reponse() throws Exception {
        donnerLaCle(true);

        String affichage = jouerAvec("2");

        assertTrue(affichage.contains("Le mur pivote"));
        assertTrue(affichage.contains("[ 2 ]"));
    }
    /**
     * Vérifie qu'aucun chiffre de 0 à 9, hormis {@code 2}, ne résout l'énigme :
     * le mur ne pivote pas et un message d'échec est affiché.
     *
     * @throws Exception si la modification du champ par réflexion échoue
     */
    @Test
    void aucun_autre_chiffre_nest_la_bonne_reponse() throws Exception {
        donnerLaCle(true);

        for (int chiffre = 0; chiffre <= 9; chiffre++) {
            if (chiffre != 2) {
                String affichage = jouerAvec(String.valueOf(chiffre));

                assertFalse(affichage.contains("Le mur pivote"),
                        "Le chiffre " + chiffre + " ne devrait pas ouvrir le mur");
                assertTrue(affichage.contains("Rien ne se passe"),
                        "Le chiffre " + chiffre + " devrait afficher un échec");
            }
        }
    }
      /**
     * Vérifie qu'avec la clé, la porte s'ouvre et que la devinette est bien posée au joueur.
     *
     * @throws Exception si la modification du champ par réflexion échoue
     */
    @Test
    void avec_la_cle_la_porte_souvre_et_lenigme_est_posee() throws Exception {
        donnerLaCle(true);

        String affichage = jouerAvec("2");

        assertTrue(affichage.contains("Vous insérez la petite clé"));
        assertTrue(affichage.contains("Mon double, augmenté de six"));
    }
     /**
     * Vérifie que sans la clé, la porte reste fermée : ni la devinette ni
     * l'indice ne sont affichés, même avec la bonne réponse.
     * <p>
     * Le champ étant statique, il est remis à {@code true} à la fin du test
     * pour ne pas perturber les autres tests.
     *
     * @throws Exception si la modification du champ par réflexion échoue
     */
    @Test
    void sans_la_cle_la_porte_reste_fermee() throws Exception {
        try {
            donnerLaCle(false);

            // Même avec la bonne réponse, sans la clé on ne peut pas entrer.
            String affichage = jouerAvec("2");

            assertTrue(affichage.contains("Vous arrivez dans un couloir sombre"));
            assertFalse(affichage.contains("Vous insérez la petite clé"));
            assertFalse(affichage.contains("Mon double, augmenté de six"));
            assertFalse(affichage.contains("Le mur pivote"));
        } finally {
            donnerLaCle(true); // le champ est static : on le remet pour ne pas gêner les autres tests
        }
    }
}