import java.util.ArrayList;

public class Regles {

    public static boolean estEnPat(ArrayList<int[]> mouvements) {

        return mouvements.isEmpty();
    }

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
}


