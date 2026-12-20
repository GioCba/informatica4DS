public class TabelloneOca implements IsBoard {
    private Casella[] tabellone;

    TabelloneOca() {
        tabellone = new Casella[64];
        for (int i = 0; i < tabellone.length; i++) {
            tabellone[i] = new Casella();
        }
    }

    public void aggiungiPedina(IsPedina p) {
        CoordTabellone c = (CoordTabellone) p.getCoord();

        if (c.getPosizione() >= 0 && c.getPosizione() < tabellone.length) {
            tabellone[c.getPosizione()].aggiungiPedina(p);
        } else {
            throw new IllegalArgumentException("Posizione non valida");
        }
    }

    @Override
    public boolean isInside(IsCoord coord) {
        if (!(coord instanceof CoordTabellone c)) {
            throw new IllegalArgumentException("Coordinate non valide per il tabellone");
        }
        return c.getPosizione() >= 0 && c.getPosizione() < tabellone.length;
    }

    public void muoviPedina(IsPedina p, int dado) {
        PezzoTabellone sorgente = (PezzoTabellone) p;


        CoordTabellone destinazione = new CoordTabellone(sorgente.getCoord().getPosizione() + dado);
        if (mossaLegale(p, destinazione)) {
            CoordTabellone partenza = (CoordTabellone) p.getCoord();

            int idxPartenza = partenza.getPosizione();
            int idxArrivo = destinazione.getPosizione();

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
            p.setPosizione(destinazione);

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
        int nGiocatori = 1;

        for (int i = 0; i < tabellone.length; i++) {
            IsPedina[] pedine = tabellone[i].getPedine();
            if (tabellone[i].getDl() == 0) {
                res += "[ ] ";
            } else {
                res += "[ ";

                int n = tabellone[i].getDl();
                for (int j = 0; j < n; j++) {
                    String colore = "";

                    switch(nGiocatori) {
                        case 1:
                            // code block
                            colore = Colori.BLU;
                            break;
                        case 2:
                            // code block
                            colore = Colori.GIALLO;
                            break;
                        case 3:
                            colore = Colori.ROSSO;
                            break;
                        case 4:
                            colore = Colori.VERDE;
                            break;
                        default:
                            colore = "";
                            // code block
                    }
                    res += colore + pedine[j].getSimbolo() + Colori.RESET + " ";
                    nGiocatori++;
                }

                res += "] ";
            }
        }

        return res;
    }
}
