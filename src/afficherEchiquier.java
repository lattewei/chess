public class afficherEchiquier {

    public static void afficherEchiquier(int[][] t) {

        for (int i = 0; i < t.length; i++) {

            for (int j = 0; j < t[i].length; j++) {

                switch (t[i][j]) {

                    case 0:
                        System.out.print(".");
                        break;
                    case 2:
                        System.out.print("R");
                        break;
                    case 3:
                        System.out.print("N");
                        break;
                    case 4:
                        System.out.print("B");
                        break;
                    case 5:
                        System.out.print("Q");
                        break;
                    case 6:
                        System.out.print("K");
                        break;
                    case -2:
                        System.out.print("r");
                        break;
                    case -3:
                        System.out.print("n");
                        break;
                    case -4:
                        System.out.print("b");
                        break;
                    case -5:
                        System.out.print("q");
                        break;
                    case -6:
                        System.out.print("k");
                        break;
                }
                System.out.print(" ");
            }
            System.out.println();
        }


    }
}
