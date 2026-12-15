import java.util.Scanner;

public class main {

    public static void main (String[] args) {

        int[][] echiquier = new int[8][8];
        Scanner sc = new Scanner(System.in);
        String coordinate;
        int ligneDepart, colonneDepart, ligneArrivee, colonneArrivee;

        afficherEchiquier.clear();
        initialiserEchiquier.initializeEchiquier(echiquier);

        afficherEchiquier.afficherEchiquier(echiquier);

        int[] posDepart = new int[2];
        int[] posArrivee = new int[2];

        boolean enCours = true;
        while (enCours) {


            mouvement.deplacerPiece(echiquier, mouvement.saisirCoup(sc));

            afficherEchiquier.clear();
            afficherEchiquier.afficherEchiquier(echiquier);


        }
    }
}