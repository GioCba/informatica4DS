public interface IsPedina {
    IsCoord getCoord();
    void setPosizione(IsCoord nuovaPos);
    boolean mossaLegale(IsCoord coord);
    String getSimbolo();
}
