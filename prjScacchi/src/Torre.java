public class Torre extends PezzoScacchi {
    private boolean firstMove;
    Torre(CoordScacchiera posizione, int colore) {
        super(posizione, colore);
        firstMove = true;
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

        int diffR = Math.abs(destR - getRiga());
        int diffC = Math.abs(destC - getColonna());

        return (diffC > 0 && diffR == 0) || (diffR > 0 && diffC == 0);
    }

    @Override
    public String getSimbolo() {
        return "♖";
    }

    @Override
    public String getPGN() {
        return "R";
    }
}
