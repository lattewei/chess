import java.util.ArrayList;

public class Mouvement {

    public static void deplacerPiece(int[][] echiquier, int[] coup) {

        if (coup == null) {
            return;
        }

        int ld = coup[0];
        int cd = coup[1];
        int la = coup[2];
        int ca = coup[3];

        int piece = echiquier[ld][cd];

        if (piece == Constantes.VIDE || (ld == la && cd == ca)) {
            return;
        }

        echiquier[la][ca] = piece;
        echiquier[ld][cd] = Constantes.VIDE;

        // promotion automatique en dame
        if (Math.abs(piece) == Constantes.PION && (la == 0 || la == 7)) {
            if (piece > 0) {
                echiquier[la][ca] = Constantes.DAME;    // dame blanche
            } else {
                echiquier[la][ca] = -Constantes.DAME;   // dame noire
            }
        }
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

    public static boolean moveKing(int[][] echiquier, int ld, int cd, int la, int ca) {
        if(ld == la && cd == ca) {
            return false;
        }

        int vertical = Math.abs(la-ld);
        int horizontal = Math.abs(ca-cd);

        if (vertical > 1 || horizontal > 1) {
            return false;
        }

        if(echiquier[ld][cd] * echiquier[la][ca] > 0) {
            return false;
        }

        return true;

    }

    public static boolean movePawn(int[][] echiquier, int ld, int cd, int la, int ca) {


        if (ld < 0 || ld > 7 || cd < 0 || cd > 7
                || la < 0 || la > 7 || ca < 0 || ca > 7) {
            return false;
        }

        int piece = echiquier[ld][cd];


        if (piece == Constantes.VIDE) {
            return false;
        }


        int direction;
        int rangeeDepart;
        if (piece > 0) {
            direction = -1;
            rangeeDepart = 6;
        } else {
            direction = 1;
            rangeeDepart = 1;
        }


        if (cd == ca && la == ld + direction && echiquier[la][ca] == Constantes.VIDE) {
            return true;
        }


        if (cd == ca && ld == rangeeDepart && la == ld + 2 * direction && echiquier[ld + direction][ca] == Constantes.VIDE && echiquier[la][ca] == Constantes.VIDE) {
            return true;
        }

        if (Math.abs(ca - cd) == 1 && la == ld + direction
                && echiquier[la][ca] != Constantes.VIDE
                && piece * echiquier[la][ca] < 0) {
            return true;
        }

        return false;
    }

    public static ArrayList<int[]> coupGlissants(int[][] echiquier, int ld, int cd, int[] direction) {

        ArrayList<int[]> coordonneeValides = new ArrayList<>();

        int l = ld + direction[0];
        int c = cd + direction[1];


        while ((l <= 7 && c <= 7) && (l >= 0 && c >= 0)) {

            if (echiquier[l][c] == Constantes.VIDE) {

                coordonneeValides.add(new int[]{ld, cd, l, c});
            }
            else if (echiquier[l][c] != Constantes.VIDE) {
                if (echiquier[ld][cd] * echiquier[l][c] < 0) {
                    coordonneeValides.add(new int[]{ld, cd, l, c});
                    return coordonneeValides;

                }
                else {
                    return coordonneeValides;
                }
            }

            l += direction[0];
            c += direction[1];
        }
        return coordonneeValides;
    }

    public static int[][] getDirection(int typePiece) {
        int[][] direction;
        switch (Math.abs(typePiece)) {
            case Constantes.TOUR:
                direction = new int[][]{{-1 , 0},{1 , 0},{0 , 1},{0, -1}};
                break;
            case Constantes.FOU:
                direction = new int[][]{{-1 , 1},{-1 , -1},{1 , -1},{1, 1}};
                break;
            case Constantes.DAME:
                direction = new int[][]{{-1 , 1},{-1 , -1},{1 , -1},{1, 1}, {-1 , 0},{1 , 0},{0 , 1},{0, -1}};
                break;
            default:
                direction = new int[0][0];
        }
        return direction;
    }


    public static ArrayList<int[]> coupsPossibles(int[][] echiquier, int couleur) {

        ArrayList<int[]> coups = new ArrayList<>();
        int[][] direction;

        for (int i = 0; i < echiquier.length; i++) {
            for (int j = 0; j < echiquier[i].length; j++) {


                if (couleur * echiquier[i][j] > 0) {
                    int typePiece = Math.abs(echiquier[i][j]);

                    if (typePiece == Constantes.TOUR || typePiece == Constantes.FOU || typePiece == Constantes.DAME) { // verifie si on a une tour, un fou, ou une dame
                        direction = getDirection(typePiece);
                        for (int d = 0; d < direction.length; d++) {
                            coups.addAll(coupGlissants(echiquier, i, j, direction[d])); // addAll ajoute tous les tableaux présent dans la liste dans notre nouvelle liste
                        }
                    }



                    else if (typePiece == Constantes.PION) {
                        int directionPion;
                        if (echiquier[i][j] > 0) {
                            directionPion = -1;
                        } else {
                            directionPion = 1;
                        }

                        int[] dl = {directionPion, 2 * directionPion, directionPion, directionPion}; // c'est la liste des variations de la direction avec tous les coups qu'un pion peut faire
                        /* Exemple :
                        * Si je suis en e2, je peux uniquement aller en e3, e4, d3 et f3.
                        * Lorsqu'on regarde la ligne, pour aller en e3 elle augmente/diminue de 1, pour e4 et 2, et pour d3 et f3 aussi de 1
                        * On retrouve donc notre tableau. Pour les colonnes, c'est le même principe, mais pas besoin de connaitre la direction donc on l'écrit en clair.
                        * */
                        int[] dc = {0, 0, -1, 1};

                        for (int k = 0; k < 4; k++) {
                            int la = i + dl[k];
                            int ca = j + dc[k];
                            if (la >= 0 && la < 8 && ca >= 0 && ca < 8 && movePawn(echiquier, i, j, la, ca)) { // on vérifie que le coups avec les coordonnées + les variations est possible
                                coups.add(new int[]{i, j, la, ca});
                            }
                        }
                    }

                    else if (typePiece == Constantes.CAVALIER) {
                        int[] dl = {-2, -2, -1, -1, 1, 1, 2, 2}; // exactement le même principe que pour le pion
                        int[] dc = {-1, 1, -2, 2, -2, 2, -1, 1};

                        for (int k = 0; k < 8; k++) {
                            int la = i + dl[k];
                            int ca = j + dc[k];
                            if (la >= 0 && la < 8 && ca >= 0 && ca < 8 && moveKnight(echiquier, i, j, la, ca)) {
                                coups.add(new int[]{i, j, la, ca});
                            }
                        }
                    }
                    else if (typePiece == Constantes.ROI) {
                        int[] dl = {-1, -1, -1, 0, 0, 1, 1, 1}; // encore le même principe que pour le pion
                        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

                        for (int k = 0; k < 8; k++) {
                            int la = i + dl[k];
                            int ca = j + dc[k];
                            if (la >= 0 && la < 8 && ca >= 0 && ca < 8
                                    && moveKing(echiquier, i, j, la, ca)) {
                                coups.add(new int[]{i, j, la, ca});
                            }
                        }
                    }

                }
            }
        }
        return coups;
    }
}