public class Tabellone {
    private Casella[] tabellone;

    Tabellone(int caselle) {
        tabellone = new Casella[caselle];
        for (int i = 0; i < tabellone.length; i++) {
            tabellone[i] = new Casella();
        }
    }

    public void aggiungiPedina(IsPedina p) {
        CoordTabellone c = (CoordTabellone) p.getPosizione();

        tabellone[c.getPosizione()].aggiungiPedina(p);
    }

    public void muoviPedina(IsPedina p, IsCoord destinazione) {
        if (mossaLegale(p, destinazione)) {
            CoordTabellone partenza = (CoordTabellone) p.getPosizione();
            CoordTabellone arrivo = (CoordTabellone) destinazione;

            int idxPartenza = partenza.getPosizione();
            int idxArrivo = arrivo.getPosizione();

            Casella cPartenza = tabellone[idxPartenza];
            IsPedina[] pedine = cPartenza.getPedine();
            int n = cPartenza.getDl();

            for (int i = 0; i < n; i++) {
                if (pedine[i].equals(p)) {
                    cPartenza.rimuoviPedina(i);
                    break;
                }
            }

            // Se aggiungi setPosizione(IsCoord) su IsPedina/Pedina:
            // p.setPosizione(destinazione);

            tabellone[idxArrivo].aggiungiPedina(p);
        }
    }

    public boolean mossaLegale(IsPedina p, IsCoord destinazione) {
        boolean legale;
        if (p == null || !(destinazione instanceof CoordTabellone dest)) {
            legale = false;
        } else {
            int pos = dest.getPosizione();
            if (pos < 0 || pos >= tabellone.length) {
                legale = false;
            } else {
                legale = p.mossaLegale(destinazione);
            }
        }

        return legale;
    }

    @Override
    public String toString() {
        String res = "";

        for (int i = 0; i < tabellone.length; i++) {
            IsPedina[] pedine = tabellone[i].getPedine();
            if (tabellone[i].getDl() == 0) {
                res += "[ ] ";
            } else {
                res += "[ ";

                int n = tabellone[i].getDl();
                for (int j = 0; j < n; j++) {
                    res += pedine[j].getSimbolo() + " ";
                }

                res += "] ";
            }
        }

        return res;
    }
}
