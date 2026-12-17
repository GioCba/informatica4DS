public class Alfiere extends PezzoScacchi {
    Alfiere(CoordScacchiera posizione, int colore) {
        super(posizione, colore);
    }

    @Override
    public boolean mossaLegale(IsCoord pos) {
        if (pos instanceof CoordScacchiera s) {
            int destR = s.getRiga();
            int destC = s.getColonna();

            if (destR < 0 || destR > 7 || destC < 0 || destC > 7) {
                throw new IllegalArgumentException("Coordinate non valide");
            }

            int diffR = Math.abs(destR - getRiga());
            int diffC = Math.abs(destC - getColonna());

            return diffC == diffR && diffC > 0;
        } else {
            throw new IllegalArgumentException("Coordinate non valide");
        }
    }

    @Override
    public String getSimbolo() {
        return "♗";
    }

    @Override
    public String getPGN() {
        return "B";
    }
}
