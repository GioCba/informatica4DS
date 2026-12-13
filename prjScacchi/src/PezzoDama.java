public class PezzoDama extends Pedina implements IsPedina {
    PezzoDama(CoordScacchiera posizione) {
        super(posizione);

        int riga = posizione.getRiga();
        int colonna = posizione.getColonna();

        CoordScacchiera p = (CoordScacchiera) this.posizione;

        if (riga % 2 == 0 && colonna % 2 == 0) {
            p.setColonna(colonna);
        } else if (riga % 2 == 1 && colonna % 2 == 1) {
            p.setColonna(colonna);
        } else {
            throw new IllegalArgumentException("Coordinate non valide (pedina deve essere su casella nera)");
        }
    }

    @Override
    public CoordScacchiera getPosizione() {
        return (CoordScacchiera) posizione;
    }

    @Override
    public void setPosizione(IsCoord nuovaPos) {
        if (nuovaPos instanceof CoordScacchiera nPos && mossaLegale(nPos)) {
            posizione = nPos;
        }
    }

    @Override
    public boolean mossaLegale(IsCoord posizione) {
        int diffR = 0;
        int diffC = 0;
        if (posizione instanceof CoordScacchiera pos) {
            CoordScacchiera p = (CoordScacchiera) this.posizione;
            diffR = Math.abs(pos.getRiga() - p.getRiga());
            diffC = Math.abs(pos.getColonna() - p.getColonna());
        }


        return diffR == diffC && diffC == 1;
    }

    @Override
    public String getSimbolo() {

        // DAMA: ⛂

        return "⛀";
    }
}