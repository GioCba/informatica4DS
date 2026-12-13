public class Re extends PezzoScacchi {
    Re(CoordScacchiera posizione) {
        super(posizione);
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

        return (diffC <= 1 && diffR <= 1) && (diffR > 0 || diffC > 0);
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
