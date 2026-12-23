package src;

import java.util.Scanner;

/**
 * Représente l'énigme du dossier médical,
 * première énigme du niveau Hôpital.
 * Le joueur doit retrouver deux chiffres à partir
 * des informations du dossier médical.
 *
 * @author Coline
 */
public class EnigmeDossierMedical extends Enigme {

    /**
     * Construit l'énigme du dossier médical.
     * @param chrono le chronomètre du jeu
     */
    public EnigmeDossierMedical(Chronometre chrono, Scanner scanner) {
        super("Le dossier médical", chrono, scanner);
    }

    /**
     * Lance le déroulement de l'énigme.
     * Le joueur doit identifier le patient et calculer
     * sa fréquence cardiaque divisée par 20.
     *
     * @see src.Enigme#jouer()
     */
    @Override
    public void jouer() {

        Scanner scanner = new Scanner(System.in);
        String reponse = "";

        System.out.println("\nUn dossier médical est posé sur le lit.");
        System.out.println("Vous décidez de l'examiner.");

        Affichage.separation();

        System.out.println("DOSSIER MÉDICAL - PATIENT");
        System.out.println("Numéro du patient : 3");
        System.out.println("Fréquence cardiaque : 80 battements/minute");

        Affichage.separation();

        System.out.println("Une note manuscrite indique :");
        System.out.println("\"Le premier chiffre est celui qui identifie");
        System.out.println("le patient. Mais pour trouver le suivant,");
        System.out.println("comptez les battements de son cœur");
        System.out.println("et divisez-les par 20.\"");

        System.out.println("\nQuel est le nombre à deux chiffres ?");

        while (!reponse.equals("34") && !chrono.estTermine()) {

            System.out.print("Votre réponse : ");
            reponse = scanner.next();

            if (chrono.estTermine()) {
                return;
            }

            if (reponse.equals("34")) {

                Affichage.reussite(
                    "Le dossier révèle une information importante..."
                );

                System.out.println("Vous avez trouvé les deux premiers chiffres !");

            } else {

                Affichage.echec(
                    "Une alarme médicale se déclenche..."
                );

                chrono.ajouterMalus(10);

                System.out.println("Pénalité : -10 secondes");
                System.out.println(
                    "Temps restant : " + chrono.tempsRestant() + " secondes"
                );

                Affichage.separation();
            }
        }
    }
}
