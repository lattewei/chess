import java.util.ArrayList;



public class IA {

    public static final int PROFONDEUR = 4;
    public static final int INFINI = 100000;

    public static int[][] tablePion = {
            {  0,   0,   0,   0,   0,   0,   0,   0},
            { 50,  50,  50,  50,  50,  50,  50,  50},
            { 10,  10,  20,  30,  30,  20,  10,  10},
            {  5,   5,  10,  25,  25,  10,   5,   5},
            {  0,   0,   0,  20,  20,   0,   0,   0},
            {  5,  -5, -10,   0,   0, -10,  -5,   5},
            {  5,  10,  10, -20, -20,  10,  10,   5},
            {  0,   0,   0,   0,   0,   0,   0,   0}
    };

    public static int[][] tableCavalier = {
            {-50, -40, -30, -30, -30, -30, -40, -50},
            {-40, -20,   0,   0,   0,   0, -20, -40},
            {-30,   0,  10,  15,  15,  10,   0, -30},
            {-30,   5,  15,  20,  20,  15,   5, -30},
            {-30,   0,  15,  20,  20,  15,   0, -30},
            {-30,   5,  10,  15,  15,  10,   5, -30},
            {-40, -20,   0,   5,   5,   0, -20, -40},
            {-50, -40, -30, -30, -30, -30, -40, -50}
    };

    public static int[][] tableFou = {
            {-20, -10, -10, -10, -10, -10, -10, -20},
            {-10,   0,   0,   0,   0,   0,   0, -10},
            {-10,   0,   5,  10,  10,   5,   0, -10},
            {-10,   5,   5,  10,  10,   5,   5, -10},
            {-10,   0,  10,  10,  10,  10,   0, -10},
            {-10,  10,  10,  10,  10,  10,  10, -10},
            {-10,   5,   0,   0,   0,   0,   5, -10},
            {-20, -10, -10, -10, -10, -10, -10, -20}
    };

    public static int[][] tableTour = {
            {  0,  0,  0,  0,  0,  0,  0,  0},
            {  5, 10, 10, 10, 10, 10, 10,  5},
            { -5,  0,  0,  0,  0,  0,  0, -5},
            { -5,  0,  0,  0,  0,  0,  0, -5},
            { -5,  0,  0,  0,  0,  0,  0, -5},
            { -5,  0,  0,  0,  0,  0,  0, -5},
            { -5,  0,  0,  0,  0,  0,  0, -5},
            {  0,  0,  0,  5,  5,  0,  0,  0}
    };

    public static int[][] tableDame = {
            {-20, -10, -10,  -5,  -5, -10, -10, -20},
            {-10,   0,   0,   0,   0,   0,   0, -10},
            {-10,   0,   5,   5,   5,   5,   0, -10},
            { -5,   0,   5,   5,   5,   5,   0,  -5},
            {  0,   0,   5,   5,   5,   5,   0,  -5},
            {-10,   5,   5,   5,   5,   5,   0, -10},
            {-10,   0,   5,   0,   0,   0,   0, -10},
            {-20, -10, -10,  -5,  -5, -10, -10, -20}
    };

    public static int[][] tableRoi = {
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-20, -30, -30, -40, -40, -30, -30, -20},
            {-10, -20, -20, -20, -20, -20, -20, -10},
            { 20,  20,   0,   0,   0,   0,  20,  20},
            { 20,  30,  10,   0,   0,  10,  30,  20}
    };

    public static int evaluer(int[][] echiquier) {

        int somme = 0;

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                int piece = echiquier[i][j];

                if (piece == Constantes.PION) {
                    somme += 100 + tablePion[i][j];
                }

                else if (piece == -Constantes.PION) {
                    somme -= 100 + tablePion[7 - i][7 - j];
                }

                else if (piece == Constantes.CAVALIER) {
                    somme += 320 + tableCavalier[i][j];
                }

                else if (piece == -Constantes.CAVALIER) {
                    somme -= 320 + tableCavalier[7 - i][7 - j];
                }

                else if (piece == Constantes.FOU) {
                    somme += 330 + tableFou[i][j];
                }

                else if (piece == -Constantes.FOU) {
                    somme -= 330 + tableFou[7 - i][7 - j];
                }

                else if (piece == Constantes.TOUR) {
                    somme += 500 + tableTour[i][j];
                }

                else if (piece == -Constantes.TOUR) {
                    somme -= 500 + tableTour[7 - i][7 - j];
                }

                else if (piece == Constantes.DAME) {
                    somme += 900 + tableDame[i][j];
                }

                else if (piece == -Constantes.DAME) {
                    somme -= 900 + tableDame[7 - i][7 - j];
                }

                else if (piece == Constantes.ROI) {
                    somme += tableRoi[i][j];
                }

                else if (piece == -Constantes.ROI) {
                    somme -= tableRoi[7 - i][7 - j];
                }
            }
        }

        return somme;
    }

    public static int[] choisirCoup(int[][] echiquier, int couleur) {
        int meilleureNote = 0;
        if (couleur == Constantes.BLANC) {
            meilleureNote = Integer.MIN_VALUE;
        } else if (couleur == Constantes.NOIR) {
            meilleureNote = Integer.MAX_VALUE;

        }

        int[] meilleurCoup = null;
        int note;


        ArrayList<int[]> legaux;
        legaux = Regles.coupsLegaux(echiquier, couleur);


        for (int i = 0; i < legaux.size(); i++) {
            int[][] copie = new int[8][8];
            for (int j = 0; j < 8; j++) {

                copie[j] = echiquier[j].clone();

            }
            Mouvement.deplacerPiece(copie, legaux.get(i));
            note = minimax(copie, -couleur, PROFONDEUR-1);
            if (couleur == Constantes.BLANC) {
                if (note > meilleureNote) {
                    meilleureNote = note;
                    meilleurCoup = legaux.get(i);
                    
                }
            }
            else if (couleur == Constantes.NOIR) {
                if (note < meilleureNote) {
                    meilleureNote = note;
                    meilleurCoup = legaux.get(i);

                }
            }

        }
        return meilleurCoup;
    }

    public static int minimax(int[][] echiquier, int couleur, int profondeur) {

        if (profondeur == 0) {

            return evaluer(echiquier);
        }

        int max;
        int score;
        int[][] copie;

        ArrayList<int[]> legaux = Regles.coupsLegaux(echiquier, couleur);

        if (legaux.size() == 0) {

            if (Regles.estEnEchec(echiquier, couleur)) {

                if (couleur == Constantes.BLANC) {

                    return -INFINI;

                }
                else {

                    return INFINI;
                }
            }
            else {
                return 0;
            }

        }

        if (couleur == Constantes.BLANC) {

            max = -INFINI;
            for (int i = 0; i < legaux.size(); i++) {
                copie = new int[8][8];
                for (int j = 0; j < echiquier.length; j++) {
                    copie[j] = echiquier[j].clone();

                }
                Mouvement.deplacerPiece(copie, legaux.get(i));
                score = minimax(copie, -couleur, (profondeur-1));
                if (score > max) {
                    max = score;
                }




            }
            return max;
        }
        else {

            max = INFINI;
            for (int i = 0; i < legaux.size(); i++) {
                copie = new int[8][8];
                for (int j = 0; j < echiquier.length; j++) {
                    copie[j] = echiquier[j].clone();

                }
                Mouvement.deplacerPiece(copie, legaux.get(i));
                score = minimax(copie, -couleur, (profondeur-1));
                if (score < max) {
                    max = score;
                }




            }
            return max;
        }
    }

    

}
