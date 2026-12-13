public class CoordScacchiera implements IsCoord {
    private int riga;
    private int colonna;

    CoordScacchiera(int riga, int colonna) {
        this.riga = riga;
        this.colonna = colonna;
    }

    public int getRiga() {
        return riga;
    }

    public int getColonna() {
        return colonna;
    }

    public void setRiga(int riga) {
        this.riga = riga;
    }

    public void setColonna(int colonna) {
        this.colonna = colonna;
    }

    @Override
    public String posizione() {
        return "R: " + riga + "\nC: " + colonna;
    }
}
