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
        if (echiquier[la][ca] * echiquier[ld][cd] > 0) { // - fois - donne +, + fois + donne +, alors si on a un resultat positif c'est que les deux cases sont occupées par la meme couleur
            return false;
        }

        return true;
    }


    public static boolean moveKnight(int[][] echiquier, int ld, int cd, int la, int ca) {

        if (ld == la && cd == ca) { // verifie si on essaye de bouger sur la meme case
            return false;
        }

        int vertical = Math.abs(la-ld);
        int horizontal = Math.abs(ca-cd);

        if (!((vertical == 2 && horizontal == 1) || (vertical == 1 && horizontal == 2))) {
            return false;
        }

        if (echiquier[ld][cd] * echiquier[la][ca] > 0) {

            return false;

        }

        return true;
    }
}


