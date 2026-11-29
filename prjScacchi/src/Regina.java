public class Regina extends Pezzo {
    Regina(int riga, int colonna) {
        super(riga, colonna);
    }

    @Override
    public boolean mossaLegale(int destR, int destC) {
        if (destR < 0 || destR > 7 || destC < 0 || destC > 7) {
            throw new IllegalArgumentException("Coordinate non valide");
        }

        int diffR = Math.abs(destR - getRiga());
        int diffC = Math.abs(destC - getColonna());

        boolean ortogonale = (diffC > 0 && diffR == 0) || (diffR > 0 && diffC == 0);
        boolean diagonale = diffC == diffR && diffC > 0;

        return ortogonale || diagonale;
    }

    @Override
    public String getSimbolo() {
        return "♕";
    }

    @Override
    public String getPGN() {
        return "Q";
    }
}
