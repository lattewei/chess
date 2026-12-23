import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Reglestest {


    @Test
    public void coupsLegaux(){
        int[][] echiquier = new int[8][8];
        Initialisation.initialiserEchiquier(echiquier);

        ArrayList<int[]> liste = Regles.coupsLegaux(echiquier, Constantes.BLANC);

        assertEquals(20, liste.size());



        echiquier = new int[8][8];
        echiquier[7][4] = Constantes.ROI;
        echiquier[6][4] = Constantes.CAVALIER;
        echiquier[0][4] = -Constantes.TOUR;

        liste = Regles.coupsLegaux(echiquier, Constantes.BLANC);

        assertEquals(4, liste.size());



        echiquier = new int[8][8];
        echiquier[7][4] = Constantes.ROI;
        echiquier[0][4] = -Constantes.TOUR;

        liste = Regles.coupsLegaux(echiquier, Constantes.BLANC);
        assertEquals(4, liste.size());



        echiquier = new int[8][8];
        echiquier[0][6] = -Constantes.ROI;
        echiquier[1][5] = -Constantes.PION;
        echiquier[1][6] = -Constantes.PION;
        echiquier[1][7] = -Constantes.PION;
        echiquier[0][4] = Constantes.TOUR;
        echiquier[7][4] = Constantes.ROI;

        liste = Regles.coupsLegaux(echiquier, Constantes.NOIR);
        assertEquals(0, liste.size());










    }

}
