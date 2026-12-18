import java.util.ArrayList;

public class Mouvement {

    public static void deplacerPiece(int[][] echiquier, int[] coup) {
        if (echiquier[coup[0]][coup[1]] != 0) {
            echiquier[coup[2]][coup[3]] = echiquier[coup[0]][coup[1]];
            echiquier[coup[0]][coup[1]] = 0;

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
        int direction;

        if(echiquier[ld][cd] > 0){
            direction = -1; //blanc
        } else {
            direction = 1; //noir
        }


        // Avancer d'une case
        if (cd == ca && la == ld + direction && echiquier[la][cd] == 0) {
            return true;
        }

        // Avancer de deux cases
        if (cd == ca && la == ld + 2*direction && echiquier[la][cd] == 0
                && echiquier[ld + direction][cd] == 0
                && (ld == 6 || ld == 1) ) {

            return true;

        }

        // En diagonale
        if (Math.abs(ca - cd) == 1 && la == ld + direction && echiquier[la][ca] != 0
                && echiquier[ld][cd] * echiquier[la][ca] < 0) {

            return true;
        }
        return false;
    }

    public static ArrayList<int[]> coupGlissants(int[][] echiquier, int ld, int cd, int[] direction) {

        ArrayList<int[]> coordonneeValides = new ArrayList<>();

        int l = ld + direction[0];
        int c = cd + direction[1];


        while ((l <= 7 && c <= 7) && (l >= 0 && c >= 0)) {

            if (echiquier[l][c] == 0) {

                coordonneeValides.add(new int[]{ld, cd, l, c});
            }
            else if (echiquier[l][c] != 0) {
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
            case 2:
                direction = new int[][]{{-1 , 0},{1 , 0},{0 , 1},{0, -1}};
                break;
            case 4:
                direction = new int[][]{{-1 , 1},{-1 , -1},{1 , -1},{1, 1}};
                break;
            case 5:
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
                    if (Math.abs(echiquier[i][j]) == 2 || Math.abs(echiquier[i][j]) == 4 || Math.abs(echiquier[i][j]) == 5) {
                        direction = getDirection(Math.abs(echiquier[i][j]));
                        for (int d = 0; d < direction.length; d++) {
                            coups.addAll(coupGlissants(echiquier, i, j, direction[d]));
                        }
                    }



                    else if (Math.abs(echiquier[i][j]) == 1) {
                        for (int x = 0; x < echiquier.length; x++) {
                            for (int y = 0; y < echiquier[x].length; y++) {
                                if (movePawn(echiquier, i, j, x, y)) {
                                    coups.add(new int[]{i, j, x, y});
                                }

                                }
                            }
                        }
                    else if (Math.abs(echiquier[i][j]) == 3) {

                        for (int x = 0; x < echiquier.length; x++) {
                            for (int y = 0; y < echiquier[x].length; y++) {
                                if (moveKnight(echiquier, i, j, x, y)) {
                                    coups.add(new int[]{i, j, x, y});
                                }

                            }
                        }
                    }
                    else if (Math.abs(echiquier[i][j]) == 6) {

                        for (int x = 0; x < echiquier.length; x++) {
                            for (int y = 0; y < echiquier[x].length; y++) {
                                if (moveKing(echiquier, i, j, x, y)) {
                                    coups.add(new int[]{i, j, x, y});
                                }

                            }
                        }
                    }

                }
            }
        }
        return coups;
    }
}