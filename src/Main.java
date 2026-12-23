import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int[][] echiquier = new int[8][8];
        Scanner sc = new Scanner(System.in);
        boolean enCours = true;
        boolean blanc = true;

        Affichage.clear();
        Initialisation.initialiserEchiquier(echiquier);
        Affichage.afficherEchiquier(echiquier);

        while (enCours) {

            Affichage.afficherTour(blanc);

            int[] coup = Utilisateur.saisirCoup(sc);

            if (coup == null) {          // "quit"
                break;
            }

            int couleur = blanc ? Constantes.BLANC : Constantes.NOIR;

            if (!Regles.estCoupLegal(echiquier, coup, couleur)) {
                System.out.println("Coup illégal, réessayez.");
                continue; // continue fais recommencer la boucle au début, ducoup ca change pas le joueur qui doit jouer
            }

            Mouvement.deplacerPiece(echiquier, coup);
            blanc = !blanc;

            Affichage.clear();
            Affichage.afficherEchiquier(echiquier);

            int adversaire = -couleur;

            if (Regles.estEnEchecEtMat(echiquier, adversaire)) {
                System.out.println("Échec et mat ! Les " + (couleur == Constantes.BLANC ? "blancs" : "noirs") + " gagnent.");
                enCours = false;
            } else if (Regles.estEnPat(echiquier, adversaire)) {
                System.out.println("Pat ! Match nul.");
                enCours = false;
            } else if (Regles.estEnEchec(echiquier, adversaire)) {
                System.out.println("Échec !");
            }
        }

        sc.close();
    }
}