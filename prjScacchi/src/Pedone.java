public class Pedone extends Pezzo {
    private boolean primaMossa;

    Pedone(int riga, int colonna) {
        super(riga, colonna);

        primaMossa = riga == 1 || riga == 6;
    }

    @Override
    public boolean mossaLegale(int destR, int destC) {
        if (destR < 0 || destR > 7 || destC < 0 || destC > 7) {
            throw new IllegalArgumentException("Coordinate non valide");
        }

        boolean legale;

        if (destC == getColonna()) {
            if (Math.abs(destR - getRiga()) == 1) {
                legale = true;
            } else if (Math.abs(destR - getRiga()) == 2 && primaMossa) {
                legale = true;
            } else {
                legale = false;
            }
        } else {
            legale = false;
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
