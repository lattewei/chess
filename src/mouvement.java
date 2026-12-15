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

    public static boolean moveRook(int[][] echiquier, int lignedepart, int colonnedepart, int lignearrivee, int colonnearrivee) {

        if ((lignedepart != lignearrivee && colonnedepart != colonnearrivee) || (lignedepart == lignearrivee && colonnedepart == colonnearrivee)) { // verifie si on essaye de bouger en diagonale ou si on ne bouge pas du tout
            return false;
        }

        boolean vertical = false;
        boolean horizontal = false;
        int pas = 0;
        int l = lignedepart;
        int c = colonnedepart;

        if (lignedepart != lignearrivee) {
            vertical = true;
            if (lignearrivee - lignedepart < 0) {
                pas = -1;
            }
            else {
                pas = 1;
            }
        }
        else {
            horizontal = false;
            if (colonnearrivee - colonnedepart < 0) {
                pas = -1;
            }
            else {
                pas = 1;
            }
        }

        if (vertical) {

            while (lignearrivee - lignedepart != 0) {



            }

        }



        return true;
    }
}


