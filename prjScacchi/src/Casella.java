public class Casella {
    private IsPedina[] pedine;
    private int dl;

    Casella() {
        pedine = new IsPedina[4];
        dl = 0;
    }

    public int getDl() {
        return dl;
    }

    public void aggiungiPedina(IsPedina p) {
        if (dl == pedine.length) {
            IsPedina[] temp = new IsPedina[dl*2];

            for (int i = 0; i < dl; i++) {
                temp[i] = pedine[i];
            }

            pedine = temp;
        }

        pedine[dl++] =  p;
    }

    public void rimuoviPedina(int idx) {
        if (idx < 0 || idx >= dl) {
            throw new IllegalArgumentException("Indice pedina non valido");
        }
        for (int i = idx; i < dl-1; i++) {
            pedine[i] = pedine[i+1];
        }

        dl--;
        pedine[dl] = null;

    }

    public IsPedina[] getPedine() {
        return pedine;
    }
}
