public class Main {
    public static void main(String[] args) {
        Scacchiera s = new Scacchiera(0);

        Torre t1 = new Torre(new CoordScacchiera(0,0));
        Torre t2 = new Torre(new CoordScacchiera(0, 7));

        Cavallo cav1 = new Cavallo(new CoordScacchiera(0, 1));
        Cavallo cav2 = new Cavallo(new CoordScacchiera(0, 6));

        Alfiere alf1 = new Alfiere(new CoordScacchiera(0, 2));
        Alfiere alf2 = new Alfiere(new CoordScacchiera(0, 5));

        Re re1 = new Re(new CoordScacchiera(0, 4));
        Regina regina1 = new Regina(new CoordScacchiera(0, 3));

        s.aggiungiPezzo(t1);
        s.aggiungiPezzo(t2);
        s.aggiungiPezzo(cav1);
        s.aggiungiPezzo(cav2);
        s.aggiungiPezzo(alf1);
        s.aggiungiPezzo(alf2);
        s.aggiungiPezzo(re1);
        s.aggiungiPezzo(regina1);

        for (int i = 0; i < 8; i++) {
            s.aggiungiPezzo(new Pedone(new CoordScacchiera(1, i)));
        }

        System.out.println("Scacchiera iniziale");
        System.out.println(s.toString());

        System.out.println("Torre da A1 a A5 e' legale? " + t1.mossaLegale(new CoordScacchiera(4, 0)));

        System.out.println("Cavallo da B1 a C3 e' legale? " + cav1.mossaLegale(new CoordScacchiera(2,2)));

        System.out.println("Alfiere da C1 a D2 e' legale? " + alf1.mossaLegale(new CoordScacchiera(1,3)));

        System.out.println("Re da E1 a D1 e' legale? " + re1.mossaLegale(new CoordScacchiera(0, 3)));

        System.out.println("Regina da D1 a D8 e' legale? " + regina1.mossaLegale(new CoordScacchiera(7, 3)));

        Pedone pTest = new Pedone(new CoordScacchiera(1, 0));
        System.out.println("Pedone da A2 a A4 e' legale? " + pTest.mossaLegale(new CoordScacchiera(3, 0)));

        System.out.println("Pedone da A2 a A5 e' legale? " + pTest.mossaLegale(new CoordScacchiera(4, 0)));

        System.out.print("Pedone da A2 a fuori dalla scacchiera e' legale? ");

        try {
            System.out.println(pTest.mossaLegale(new CoordScacchiera(2, 8)));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        Scacchiera boardDama = new Scacchiera(1);

        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(0,0)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(0,2)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(0,4)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(0,6)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(1,1)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(1,3)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(1,5)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(1,7)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(2,0)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(2,2)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(2,4)));
        boardDama.aggiungiPezzo(new PezzoDama(new CoordScacchiera(2,6)));

        System.out.println(boardDama.toString());

        Tabellone t = new Tabellone(5);

        PezzoTabellone pedinaTabellone = new PezzoTabellone(new CoordTabellone(0));

        t.aggiungiPedina(pedinaTabellone);
        t.aggiungiPedina(new PezzoTabellone(new CoordTabellone(0)));
        t.aggiungiPedina(new PezzoTabellone(new CoordTabellone(2)));

        System.out.println("La pedina si puo' spostare da casella 0 a casella 2? " + t.mossaLegale(pedinaTabellone, new CoordTabellone(2)));

        System.out.println("La pedina si puo' spostare da casella 0 a casella 7 (fuori da tabellone)? " + t.mossaLegale(pedinaTabellone, new CoordTabellone(7)));

        System.out.println("--- PRIMA SPOSTAMENTO ---");
        System.out.println(t.toString());

        t.muoviPedina(pedinaTabellone, new CoordTabellone(1));

        System.out.println("--- POST SPOSTAMENTO ---");
        System.out.println(t.toString());

    }
}