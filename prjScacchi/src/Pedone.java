public class Pedone extends PezzoScacchi {
    private boolean firstMove;

    Pedone(CoordScacchiera posizione, int colore) {
        super(posizione, colore);

        int riga = posizione.getRiga();

        firstMove = riga == 1 || riga == 6;
    }

    public void setFirstMove(boolean firstMove) {
        this.firstMove = firstMove;
    }
    public boolean isFirstMove() {
        return firstMove;
    }

    @Override
    public boolean mossaLegale(IsCoord c) {
        CoordScacchiera coord = (CoordScacchiera) c;

        int destR = coord.getRiga();
        int destC = coord.getColonna();
        if (destR < 0 || destR > 7 || destC < 0 || destC > 7) {
            throw new IllegalArgumentException("Coordinate non valide");
        }

        int dir = (colore == 0) ? 1 : -1;
        int dR = destR - getRiga();
        int dC = destC - getColonna();

        boolean legale = false;

        if (dC == 0) {
            legale = dR == dir || (dR == 2 * dir && firstMove);
        }

        if (Math.abs(dC) == 1 && dR == dir) {
            legale = true;
        }

        return legale;
    }

    @Override
    public String getSimbolo() {
        return "♙";
    }

    @Override
    public String getPGN() {
        return "" + (char)(97+getColonna()) + (getRiga() + 1);
    }
}
