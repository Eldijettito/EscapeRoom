package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class TestEnigmePorteGelee {

    @Test
    public void testOuverturePorteAvecBarre() {
        Chronometre chrono = new Chronometre(300);
        PieceGlacee piece = new PieceGlacee(chrono, new Scanner(""));

        piece.setBarreMetallique(true);

        Scanner scanner = new Scanner("2\n");
        EnigmePorteGelee enigme =
            new EnigmePorteGelee(chrono, scanner, piece);

        assertDoesNotThrow(() -> enigme.jouer());

        assertFalse(piece.possedeBarreMetallique());
    }

    @Test
    public void testPorteSansBarreMetallique() {
        Chronometre chrono = new Chronometre(300);
        PieceGlacee piece = new PieceGlacee(chrono, new Scanner(""));

        Scanner scanner = new Scanner("2\n1\n");
        EnigmePorteGelee enigme =
            new EnigmePorteGelee(chrono, scanner, piece);

        assertDoesNotThrow(() -> enigme.jouer());

        assertFalse(piece.possedeBarreMetallique());
    }
}