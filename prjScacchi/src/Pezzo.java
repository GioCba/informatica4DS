public abstract class Pezzo {
    private int riga;
    private int colonna;

    Pezzo(int riga, int colonna) {
        if (0 <= riga && riga <= 7) {
            this.riga = riga;
        } else {
            throw new IllegalArgumentException("Riga non valida");
        }

        if (0 <= colonna && colonna <= 7) {
            this.colonna = colonna;
        } else {
            throw new IllegalArgumentException("Colonna non valida");
        }
    }

    public int getRiga() {
        return riga;
    }

    public int getColonna() {
        return colonna;
    }

    public abstract boolean mossaLegale(int riga, int colonna);
    public abstract String getPGN();
    public abstract String getSimbolo();

    public String toString() {
        String res = "Riga: " + riga;
        res += "\nColonna: " + colonna;

        return res;
    }
}
