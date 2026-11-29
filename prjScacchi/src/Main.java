public class Main {
    public static void main(String[] args) {
        Scacchiera s = new Scacchiera();

        Torre t1 = new Torre(0,0);
        Torre t2 = new Torre(0,7);

        Cavallo cav1 = new Cavallo(0, 1);
        Cavallo cav2 = new Cavallo(0, 6);

        Alfiere alf1 = new Alfiere(0, 2);
        Alfiere alf2 = new Alfiere(0, 5);

        Re re1 = new Re(0, 4);
        Regina regina1 = new Regina(0, 3);

        s.aggiungiPezzo(t1);
        s.aggiungiPezzo(t2);
        s.aggiungiPezzo(cav1);
        s.aggiungiPezzo(cav2);
        s.aggiungiPezzo(alf1);
        s.aggiungiPezzo(alf2);
        s.aggiungiPezzo(re1);
        s.aggiungiPezzo(regina1);

        for (int i = 0; i < 8; i++) {
            s.aggiungiPezzo(new Pedone(1, i));
        }

        System.out.println("Scacchiera iniziale");
        System.out.println(s.toString());

        System.out.println("Torre da A1 a A5 e' legale? " + t1.mossaLegale(4, 0));

        System.out.println("Cavallo da B1 a C3 e' legale? " + cav1.mossaLegale(2, 2));

        System.out.println("Alfiere da C1 a D2 e' legale? " + alf1.mossaLegale(1, 3));

        System.out.println("Re da E1 a D1 e' legale? " + re1.mossaLegale(0, 3));

        System.out.println("Regina da D1 a D8 e' legale? " + regina1.mossaLegale(7, 3));

        Pedone pTest = new Pedone(1, 0);
        System.out.println("Pedone da A2 a A4 e' legale? " + pTest.mossaLegale(3, 0));

        System.out.println("Pedone da A2 a A5 e' legale? " + pTest.mossaLegale(4, 0));

        System.out.println("Pedone da A2 a fuori dalla scacchiera e' legale? " + pTest.mossaLegale(2, 8));


    }
}