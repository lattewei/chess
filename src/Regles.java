import java.util.ArrayList;

public class Regles {


    public static boolean estEnEchec(int [][] echiquier, int couleur) {
       int ligneRoi = 0;
       int colonneRoi = 0;



        for (int i = 0; i < echiquier.length; i++) {
            for (int j = 0; j < echiquier[i].length; j++) {
                if (echiquier[i][j] == Constantes.ROI * couleur) {
                    ligneRoi = i;
                    colonneRoi = j;
                }

                
            }
        }
        ArrayList<int[]> coupsAdverses = Mouvement.coupsPossibles(echiquier, -couleur);

        for (int k = 0; k < coupsAdverses.size(); k++) {
            int[] coup = coupsAdverses.get(k);
            if (coup[2] == ligneRoi && coup[3] == colonneRoi) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList<int[]> coupsLegaux(int[][] echiquier, int couleur) {

        ArrayList<int[]> brut = Mouvement.coupsPossibles(echiquier, couleur);
        ArrayList<int[]> legaux = new ArrayList<>();
        int[][] copie;

        for (int i = 0; i < brut.size(); i++) {
            int[] coup = brut.get(i);

            copie = new int[8][8];
            for (int j = 0; j < 8; j++) {
                copie[j] = echiquier[j].clone();

            }
            Mouvement.deplacerPiece(copie, coup);
            if (estEnEchec(copie, couleur) == false) {

                legaux.add(coup);

            }

        }

        return legaux;


    }

    public static boolean estEnEchecEtMat(int[][] echiquier, int couleur) {

        if (estEnEchec(echiquier, couleur) && (coupsLegaux(echiquier, couleur).isEmpty())) {
            return true;
        }
        return false;
    }

    public static boolean estEnPat(int[][] echiquier, int couleur) {
        if (coupsLegaux(echiquier, couleur).isEmpty() && (!estEnEchec(echiquier, couleur))) {
            return true;
        }
        return false;

    }

    public static boolean estCoupLegal(int[][] echiquier, int[] coup, int couleur) {
        if (coup == null) {
            return false;
        }

        ArrayList<int[]> legaux = coupsLegaux(echiquier, couleur);

        for (int i = 0; i < legaux.size(); i++) {
            int[] c = legaux.get(i);
            if (c[0] == coup[0] && c[1] == coup[1] && c[2] == coup[2] && c[3] == coup[3]) {
                return true;
            }
        }
        return false;
    }
}



