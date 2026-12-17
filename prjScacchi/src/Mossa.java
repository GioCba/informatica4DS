public class Mossa {
    private CoordScacchiera da;
    private CoordScacchiera a;
    private String promozione;

    Mossa(CoordScacchiera da, CoordScacchiera a, String promozione) {
        this.da = da;
        this.a = a;
        this.promozione = promozione;
    }

    public CoordScacchiera getDa() {
        return da;
    }

    public CoordScacchiera getA() {
        return a;
    }

    public String getPromozione() {
        return promozione;
    }
}
