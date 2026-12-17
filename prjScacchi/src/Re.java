public class Re extends PezzoScacchi {
    private boolean firstMove;

    Re(CoordScacchiera posizione, int colore) {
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

        boolean normalMove = (diffC <= 1 && diffR <= 1) && (diffR > 0 || diffC > 0);
        boolean castleAttempt = firstMove && (diffC == 2 && diffR == 0);

        return normalMove || castleAttempt;
    }

    @Override
    public String getSimbolo() {
        return "♔";
    }

    @Override
    public String getPGN() {
        return "K";
    }
}
