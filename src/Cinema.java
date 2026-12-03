package src;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Correspond au Cinéma, 1er niveau du jeu.
 * Le joueur doit résoudre 3 énigmes pour pouvoir sortir du cinéma = escape game.
 *
 * @author Fanny Bouffard
 */
public class Cinema extends Piece implements Jouable {

    /** Chronomètre partagé contrôlant le temps restant du joueur. */
    private final Chronometre chrono;

    /** État actuel de la chambre (verrouillée par défaut). */
    private EtatChambre etat = EtatChambre.VERROUILLEE;

    private final Scanner scanner;

    /**
     * Construit le niveau du cinéma avec son nom, son numéro d'ordre et le chronomètre du jeu.
     *
     * @param chrono le chronomètre utilisé pour vérifier l'expiration du temps
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     */
    public Cinema(Chronometre chrono, Scanner scanner) {
        super("Cinema", 1);
        this.chrono = chrono;
        this.scanner = scanner;
    }

    /**
     * Affiche l'en-tête et le contexte narratif de début de niveau.
     */
    @Override
    public void afficherDescription() {
        Affichage.titre("NIVEAU 1 : LA DERNIERE SEANCE");

        System.out.println("Vous entrez dans un cinéma pour assister à une séance.");
        System.out.println("Les lumières s'éteignent...");
        System.out.println("Soudain, les portes se verrouillent derrière vous.");
        System.out.println("Un message apparaît sur l'écran.");
        System.out.println("Vous devez résoudre 3 énigmes pour sortir.");
        System.out.println("Le chronomètre commence !");
        Affichage.separation();
    }

    /**
     * Exécute le déroulement complet du niveau : description, enchaînement des trois énigmes,
     * vérification du chronomètre et ouverture de la sortie en cas de réussite.
     */
    @Override
    public void jouerNiveau() {
        if (estTerminee()) {
            System.out.println("Le cinéma est déjà terminé !");
            return;
        }

        afficherDescription();

        ArrayList<Enigme> enigmes = new ArrayList<>();

        enigmes.add(new EnigmeTicket(chrono, scanner));
        enigmes.add(new EnigmeProjecteur(chrono, scanner));
        enigmes.add(new EnigmeNeTeRetournePas(chrono, scanner));

        for (Enigme enigme : enigmes) {

            if (chrono.estTermine()) {
                Affichage.gameOver();
                return;
            }

            enigme.afficherNom();
            enigme.jouer();

            if (chrono.estTermine()) {
                Affichage.gameOver();
                return;
            }
        }

        ouvrirPorte();
    }

    /**
     * Déverrouille la salle si elle est encore verrouillée et affiche le message de victoire.
     */
    private void ouvrirPorte() {

        if (etat == EtatChambre.VERROUILLEE) {
            etat = EtatChambre.OUVERTE;

            Affichage.victoire(
                "Vous avez réussi à sortir du cinéma !\n"
                + "Vous pouvez maintenant passer à la salle suivante."
            );
        }
    }

    /**
     * Indique si le niveau est terminé et la sortie ouverte.
     *
     * @return {@code true} si la chambre est ouverte, {@code false} sinon
     */
    public boolean estTerminee() {
        return etat == EtatChambre.OUVERTE;
    }
}