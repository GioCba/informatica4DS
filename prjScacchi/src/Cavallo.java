public class Cavallo extends PezzoScacchi {
    Cavallo(CoordScacchiera posizione, int colore) {
        super(posizione, colore);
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

        return (diffR == 2 && diffC == 1) || (diffR == 1 && diffC == 2);
    }

    @Override
    public String getSimbolo() {
        return "♘";
    }

    @Override
    public String getPGN() {
        return "N";
    }
}
