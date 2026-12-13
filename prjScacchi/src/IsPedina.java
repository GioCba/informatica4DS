public interface IsPedina {
    IsCoord getPosizione();
    void setPosizione(IsCoord nuovaPos);
    boolean mossaLegale(IsCoord coord);
    String getSimbolo();
}
