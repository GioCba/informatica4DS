public class PezzoTabellone extends Pedina implements IsPedina {
    PezzoTabellone(CoordTabellone posizione) {
        super(posizione);
    }

    @Override
    public boolean mossaLegale(IsCoord destinazione) {
        boolean legale;

        if (!(destinazione instanceof CoordTabellone dest)) {
            legale = false;
        } else {
            CoordTabellone c = (CoordTabellone) posizione;

            int partenza = c.getPosizione();
            int arrivo = dest.getPosizione();

            int passi = arrivo - partenza;
            legale = passi >= 1 && passi <= 6;

        }

        return legale;
    }

    @Override
    public void setPosizione(IsCoord nuovaPos) {
        if (nuovaPos instanceof CoordTabellone nPos && mossaLegale(nPos)) {
            posizione = nPos;
        }
    }

    @Override
    public CoordTabellone getPosizione() {
        return (CoordTabellone) posizione;
    }

    @Override
    public String getSimbolo() {
        return "♙";
    }
}
