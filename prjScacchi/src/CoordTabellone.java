public class CoordTabellone implements IsCoord{
    private int posizione;

    CoordTabellone(int posizione) {
        this.posizione = posizione;
    }

    public int getPosizione() {
        return posizione;
    }

    @Override
    public String posizione() {
        return "Casella: " + posizione;
    }
}
