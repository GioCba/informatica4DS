public abstract class Pedina implements IsPedina {
    protected IsCoord posizione;

    protected Pedina(IsCoord posizione) {
        if (posizione == null) {
            throw new IllegalArgumentException("Posizione non valida");
        }
        this.posizione = posizione;
    }

    @Override
    public IsCoord getPosizione() {
        return posizione;
    }

    public abstract boolean mossaLegale(IsCoord destinazione);
    public abstract String getSimbolo();
}