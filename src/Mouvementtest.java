import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class Mouvementtest {

    @Test
    public void testRoi(){
        int[][] echiquier = new int[8][8];
        echiquier[4][4] = 6;

        assertTrue(Mouvement.moveKing(echiquier, 4, 4, 3, 5));
        assertTrue(Mouvement.moveKing(echiquier, 4, 4, 4, 5));
        assertFalse(Mouvement.moveKing(echiquier, 4, 4, 2, 4));
        assertFalse(Mouvement.moveKing(echiquier, 4, 4, 4, 4));

        echiquier[3][5] = -1;
        assertTrue(Mouvement.moveKing(echiquier, 4, 4, 3, 5));

        echiquier[3][5] = 1;
        assertFalse(Mouvement.moveKing(echiquier, 4, 4, 3, 5));


    }

    @Test
    public void testPionBlanc(){
        int[][] echiquier = new int[8][8];
        echiquier[6][4] = 1;

        assertTrue(Mouvement.movePawn(echiquier, 6, 4, 5, 4));
        assertTrue(Mouvement.movePawn(echiquier, 6, 4, 4, 4));
        assertFalse(Mouvement.movePawn(echiquier, 6, 4, 3, 4));
        assertFalse(Mouvement.movePawn(echiquier, 6, 4, 3, 4));

        echiquier[5][3] = -1;
        assertTrue(Mouvement.movePawn(echiquier, 6, 4, 5, 3));

        echiquier[5][3] = 1;
        assertFalse(Mouvement.movePawn(echiquier, 6, 4, 5, 3));

        echiquier[5][4] = -1;
        assertFalse(Mouvement.movePawn(echiquier, 6, 4, 5, 4));

    }

    @Test
    public void testPionNoir(){
        int[][] echiquier = new int[8][8];
        echiquier[1][4] = -1;

        assertTrue(Mouvement.movePawn(echiquier, 1, 4, 2, 4));
        assertTrue(Mouvement.movePawn(echiquier, 1, 4, 3, 4));
        assertFalse(Mouvement.movePawn(echiquier, 1, 4, 0, 4 ));
        assertFalse(Mouvement.movePawn(echiquier, 1, 4, 2, 3));

        echiquier[2][3] = 1;
        assertTrue(Mouvement.movePawn(echiquier, 1, 4, 2, 3));

        echiquier[2][3] = -1;
        assertFalse(Mouvement.movePawn(echiquier, 1, 4, 2, 3));

        echiquier[2][4] = 1;
        assertFalse(Mouvement.movePawn(echiquier, 1, 4, 2, 4));

    }

    @Test
    public void testCavalier(){
        int[][] echiquier = new int[8][8];
        echiquier[4][4] = 3;

        assertTrue(Mouvement.moveKnight(echiquier, 4, 4, 2, 5));
        assertFalse(Mouvement.moveKnight(echiquier, 4, 4, 3, 5));

        echiquier[2][5] = -1;
        assertTrue(Mouvement.moveKnight(echiquier, 4, 4, 2, 5));

        echiquier[2][5] = 1;
        assertFalse(Mouvement.moveKnight(echiquier, 4, 4, 2, 5));

        assertFalse(Mouvement.moveKnight(echiquier, 4, 4, 4, 4));

    }








}