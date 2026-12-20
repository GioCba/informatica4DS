public class Cilinder implements Resizable {
    protected Circle base;
    protected float altezza;

    public Cilinder(float altezza, Circle base) {
        this.base = new Circle(base);
        setAltezza(altezza);
    }

    public Circle getBase() {
        return base;
    }

    public float getAltezza() {
        return altezza;
    }

    public void setAltezza(float altezza) {
        if (altezza <= 0.0f) {
            throw new IllegalArgumentException("Altezza non valida");
        }
        this.altezza = altezza;
    }

    public float calcolaSuperficieBase() {
        return base.calcolaArea() * 2;
    }

    public float calcolaSuperficieLaterale() {
        return base.calcolaCirconferenza() * altezza;
    }

    public float calcolaSuperficieTotale() {
        return calcolaSuperficieLaterale() + (2 * base.calcolaArea());
    }

    public float calcolaVolume() {
        return base.calcolaArea() * altezza;
    }

    @Override
    public void resize(float percent) {
        if (percent < 0.0f) {
            throw new IllegalArgumentException("Percentuale non valida");
        }
        altezza = altezza * percent;
    }

    @Override
    public String toString() {
        String res = "Base: \n" + base.toString();
        res += "\nSuperficie Laterale: " + calcolaSuperficieLaterale() + "\n";
        res += "Superficie Totale: " + calcolaSuperficieTotale() + "\n";
        res += "Volume: " + calcolaVolume() + "\n";
        res += "Coordinate: " + base.getCentro().toString();
        return res;
    }
}
