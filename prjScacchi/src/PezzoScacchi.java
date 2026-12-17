public abstract class PezzoScacchi extends Pedina implements IsPedina {
    protected int colore;


    PezzoScacchi(CoordScacchiera posizione, int colore) {
        super(posizione);
        this.colore = colore;
    }

    public int getColore() {
        return colore;
    }

    public abstract boolean mossaLegale(IsCoord posizione);
    public abstract String getSimbolo();

    public String getPGN() {
        return "...";
    }

    public void setColonna(int colonna) {
        CoordScacchiera p = (CoordScacchiera) posizione;
        p.setColonna(colonna);
    }

    public int getRiga() {
        CoordScacchiera p = (CoordScacchiera) posizione;
        return p.getRiga();
    }

    public int getColonna() {
        CoordScacchiera p = (CoordScacchiera) posizione;
        return p.getColonna();
    }

    @Override
    public CoordScacchiera getCoord() {
        return (CoordScacchiera) posizione;
    }

    @Override
    public void setPosizione(IsCoord nuovaPos) {
        if (nuovaPos instanceof CoordScacchiera nPos && mossaLegale(nPos)) {
            posizione = nPos;
        }
    }

    @Override
    public String toString() {
        String res = "Riga: " + getRiga();
        res += "\nColonna: " + getColonna();

        return res;
    }
}
