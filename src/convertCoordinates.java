public class convertCoordinates {

    public static int[] convertir(String coordinate) {

        if (coordinate.length() < 2)  {
            int[] longueurInvalide = {-1, -1};
            return longueurInvalide;
        }

        int line = coordinate.charAt(0);
        int colonne = coordinate.charAt(1);

        if (line < 'a' || line > 'h' || colonne < '1' || colonne > '8') {
            int[] invalide = {-1, -1};
            return invalide;
        }

        int[] converted = new int[2];

        converted[0] =  8 - (colonne - '0'); // found here : https://stackoverflow.com/questions/46343616/how-can-i-convert-a-char-to-int-in-java
        converted[1] = line-'a'; // for example : 'e'-'a' return 4

        return converted;
    }
}


