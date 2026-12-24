import java.util.ArrayList;

public class IA {

    public static int evaluer(int[][] echiquier) {

        int somme = 0;

        for (int i = 0; i < echiquier.length; i++) {
            for (int j = 0; j < echiquier[i].length; j++) {

                if (Math.abs(echiquier[i][j]) == Constantes.PION) {
                    if (echiquier[i][j] > 0) {
                        somme += 1;
                    } else {
                        somme -= 1;
                    }

                } else if (Math.abs(echiquier[i][j]) == Constantes.CAVALIER || Math.abs(echiquier[i][j]) == Constantes.FOU) {

                    if (echiquier[i][j] > 0) {
                        somme += 3;
                    } else {
                        somme -= 3;
                    }

                } else if (Math.abs(echiquier[i][j]) == Constantes.TOUR) {

                    if (echiquier[i][j] > 0) {
                        somme += 5;
                    } else {
                        somme -= 5;
                    }
                } else if (Math.abs(echiquier[i][j]) == Constantes.DAME) {

                    if (echiquier[i][j] > 0) {
                        somme += 9;
                    } else {
                        somme -= 9;
                    }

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


        ArrayList<int[]> legaux = new ArrayList<>();
        legaux = Regles.coupsLegaux(echiquier, couleur);


        for (int i = 0; i < legaux.size(); i++) {
            int[][] copie = new int[8][8];
            for (int j = 0; j < 8; j++) {

                copie[j] = echiquier[j].clone();

            }
            Mouvement.deplacerPiece(copie, legaux.get(i));
            note = evaluer(copie);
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

}
