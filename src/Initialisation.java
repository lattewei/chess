public class Initialisation {

    public static void initialiserEchiquier(int[][] t) {


        // Pions blancs (rangee 6) et noirs (rangee 1)
        for (int i = 0; i < 8; i++) {
            t[6][i] = Constantes.PION;

        }
        for (int i = 0; i < 8; i++) {
            t[1][i] = -Constantes.PION;

        }

        // Pieces noires (rangee 0)
        t[0][0] = -Constantes.TOUR;
        t[0][7] = -Constantes.TOUR;

        t[0][1] = -Constantes.CAVALIER;
        t[0][6] = -Constantes.CAVALIER;

        t[0][2] = -Constantes.FOU;
        t[0][5] = -Constantes.FOU;

        t[0][3] = -Constantes.DAME;
        t[0][4] = -Constantes.ROI;

        // Pieces blanches (rangee 7)
        t[7][0] = Constantes.TOUR;
        t[7][7] = Constantes.TOUR;

        t[7][1] = Constantes.CAVALIER;
        t[7][6] = Constantes.CAVALIER;

        t[7][2] = Constantes.FOU;
        t[7][5] = Constantes.FOU;

        t[7][3] = Constantes.DAME;
        t[7][4] = Constantes.ROI;

    }

}
