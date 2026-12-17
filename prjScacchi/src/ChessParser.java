public class ChessParser {

    public static Mossa parseMove(String input) {
        String s = input.trim().toLowerCase();

        if (s.length() != 4 && s.length() != 5) {
            throw new IllegalArgumentException("Mossa non valida");
        }

        CoordScacchiera da = parseCoord(s.substring(0, 2));
        CoordScacchiera a = parseCoord(s.substring(2, 4));
        String promozione = "";

        if (s.length() == 5) {
            char p = s.charAt(4);
            if (p != 'q' && p != 'r' && p != 'b' && p != 'n') {
                throw new IllegalArgumentException("Promozione non valida: " + p);
            }
            promozione += p;
        }

        return new Mossa(da, a, promozione);
    }

    public static CoordScacchiera parseCoord(String input) {
        String s = input.trim().toLowerCase();
        if (s.length() != 2) {
            throw new IllegalArgumentException("Coord non valida");
        }

        int colonna = s.charAt(0) - 'a';
        int riga = s.charAt(1) - '1';

        if (colonna < 0 || colonna > 7 || riga < 0 || riga > 7) {
            throw new IllegalArgumentException("Coord fuori scacchiera: " + input);
        }

        return new CoordScacchiera(riga, colonna);
    }

}
