package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class TestEnigmeReactionExothermique {

    @Test
    public void testBonneReponse() {
        Chronometre chrono = new Chronometre(300);
        PieceGlacee piece = new PieceGlacee(chrono, new Scanner(""));

        Scanner scanner = new Scanner("2\n");
        EnigmeReactionExothermique enigme =
            new EnigmeReactionExothermique(chrono, scanner, piece);

        assertDoesNotThrow(() -> enigme.jouer());
    }

    @Test
    public void testMauvaiseReponse() {
        Chronometre chrono = new Chronometre(300);
        PieceGlacee piece = new PieceGlacee(chrono, new Scanner(""));

        Scanner scanner = new Scanner("1\n2\n");
        EnigmeReactionExothermique enigme =
            new EnigmeReactionExothermique(chrono, scanner, piece);

        assertDoesNotThrow(() -> enigme.jouer());
    }
}