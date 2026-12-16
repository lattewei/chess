import java.util.Scanner;

public class mouvement {

    public static void deplacerPiece(int[][] echiquier, int[] coup) {
        if (echiquier[coup[0]][coup[1]] != 0) {
            echiquier[coup[2]][coup[3]] = echiquier[coup[0]][coup[1]];
            echiquier[coup[0]][coup[1]] = 0;

        }

    }

    public static int[] saisirCoup(Scanner sc) {

        String saisie;
        int[] coup = new int[4];
        boolean enCours = false;
        int[] pos = new int[2];


        do {
            System.out.println("Entrez la première coordonnée");
            saisie = sc.nextLine();
            if (saisie.equals("quit")) {
                return null;
            }

            pos = convertCoordinates.convertir(saisie);
            coup[0] = pos[0];
            coup[1] = pos[1];

        } while (pos[0] == -1 || pos[1] == -1);

        do {

            System.out.println("Entrez la deuxième coordonnée");
            saisie = sc.nextLine();
            if (saisie.equals("quit")) {
                return null;
            }

            pos = convertCoordinates.convertir(saisie);
            coup[2] = pos[0];
            coup[3] = pos[1];

        } while (pos[0] == -1 || pos[1] == -1);

        return coup;
    }

    public static boolean moveRook(int[][] echiquier, int ld, int cd, int la, int ca) {

        if ((ld != la && cd != ca) || (ld == la && cd == ca)) { // verifie si on essaye de bouger en diagonale ou si on ne bouge pas du tout
            return false;
        }

        int pasVertical = 0;
        int pasHorizontal = 0;
        int l = ld;
        int c = cd;


        if (ld != la) {
            if (la - ld < 0) {
                pasVertical = -1;
            }
            else {
                pasVertical = 1;
            }
        }
        else {
            if (ca - cd < 0) {
                pasHorizontal = -1;
            }
            else {
                pasHorizontal = 1;
            }
        }

        while (l != la || c != ca) {
                l += pasVertical;
                c += pasHorizontal;
                if ((l!= la || c != ca) && echiquier[l][c] != 0) {
                    return false;
                }

        }
        if (echiquier[la][ca] * echiquier[ld][cd] > 0) { // verifie si la piece sur la case de depart et la piece sur la case d'arrivee ont le meme signe. Si oui, elles sont de la meme couleur = impossible de manger
            return false;
        }

        return true;
    }
}


