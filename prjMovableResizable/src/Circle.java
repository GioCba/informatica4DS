public class Circle implements Resizable {
    protected float raggio;
    protected Point centro;

    public Circle(float raggio, Point centro) {
        setRaggio(raggio);
        this.centro = new Point(centro);
    }

    public Circle(Circle other) {
        this.centro = new Point(other.centro);
        this.raggio = other.raggio;
    }

    public Point getCentro() {
        return centro;
    }

    public float calcolaArea() {
        return 3.14f * raggio * raggio;
    }

    public float calcolaCirconferenza() {
        return 3.14f * 2 * raggio;
    }

    public void setRaggio(float r) {
        if (r <= 0.0f) {
            throw new IllegalArgumentException("Raggio non valido");
        }
        raggio = r;
    }

    public float getRaggio() {
        return raggio;
    }

    public void trasla(float dx, float dy) {
        centro.trasla(dx, dy);
    }

    @Override
    public void resize(float percent) {
        if (percent < 0.0f) {
            throw new IllegalArgumentException("Percentuale non valida");
        }
        raggio = raggio * percent;
    }

    @Override
    public String toString() {
        String res = "Raggio: " + raggio + "\n";
        res += "Circonferenza: " + calcolaCirconferenza() + "\n";
        res += "Area: " + calcolaArea() + "\n";
        res += "Coordinate: " + centro.toString();
        return res;
    }
}
