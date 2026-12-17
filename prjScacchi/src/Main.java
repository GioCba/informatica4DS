import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int scelta;

        Random r = new Random();

        do {
            System.out.println("Premere 1 per Scacchi, 2 per Gioco dell'Oca o 0 per uscire");

            scelta = input.nextInt();
            // Pulizia buffer
            input.nextLine();

            if (scelta == 1) {
                String mossa;

                Scacchiera s = new Scacchiera();

                s.aggiungiPedina(new Torre(new CoordScacchiera(0, 0), 0));
                s.aggiungiPedina(new Cavallo(new CoordScacchiera(0, 1), 0));
                s.aggiungiPedina(new Alfiere(new CoordScacchiera(0, 2), 0));
                s.aggiungiPedina(new Regina(new CoordScacchiera(0, 3), 0));
                s.aggiungiPedina(new Re(new CoordScacchiera(0, 4), 0));
                s.aggiungiPedina(new Alfiere(new CoordScacchiera(0, 5), 0));
                s.aggiungiPedina(new Cavallo(new CoordScacchiera(0, 6), 0));
                s.aggiungiPedina(new Torre(new CoordScacchiera(0, 7), 0));

                s.aggiungiPedina(new Torre(new CoordScacchiera(7, 0), 1));
                s.aggiungiPedina(new Cavallo(new CoordScacchiera(7, 1), 1));
                s.aggiungiPedina(new Alfiere(new CoordScacchiera(7, 2), 1));
                s.aggiungiPedina(new Regina(new CoordScacchiera(7, 3), 1));
                s.aggiungiPedina(new Re(new CoordScacchiera(7, 4), 1));
                s.aggiungiPedina(new Alfiere(new CoordScacchiera(7, 5), 1));
                s.aggiungiPedina(new Cavallo(new CoordScacchiera(7, 6), 1));
                s.aggiungiPedina(new Torre(new CoordScacchiera(7, 7), 1));


                for (int col = 0; col < 8; col++) {
                    s.aggiungiPedina(new Pedone(new CoordScacchiera(1, col), 0));
                    s.aggiungiPedina(new Pedone(new CoordScacchiera(6, col), 1));
                }
                do {
                    System.out.println(s.toString());

                    System.out.println("-- TURNO DEL " + (s.getTurno() == 0 ? "BIANCO" : "NERO") + " -- (exit per uscire)");
                    mossa = input.nextLine();

                    if (!mossa.equalsIgnoreCase("exit")) {
                        try {
                            s.muovi(mossa);

                            if (s.isCheckmate(s.getTurno())) {
                                System.out.println(s.toString());
                                System.out.println("Scacco matto!");
                                break;
                            }
                            if (s.isStalemate(s.getTurno())) {
                                System.out.println(s.toString());
                                System.out.println("Stallo! Patta.");
                                break;
                            }
                        } catch (IllegalArgumentException e) {
                            System.out.println("Mossa non valida: " + e.getMessage());
                        }
                    }
                } while (!mossa.equalsIgnoreCase("exit"));
            } else if (scelta == 2) {
                TabelloneOca tabellone = new TabelloneOca();

                int nGiocatori;

                do {
                    System.out.println("Inserire numero giocatori (2-4)");
                    nGiocatori = input.nextInt();
                    // Pulizia buffer
                    input.nextLine();
                } while (nGiocatori < 2 || nGiocatori > 4);

                PezzoTabellone[] giocatori = new PezzoTabellone[nGiocatori];
                for (int i = 0; i < giocatori.length; i++) {
                    giocatori[i] = new PezzoTabellone(new CoordTabellone(0));
                    tabellone.aggiungiPedina(giocatori[i]);
                }

                int turno = 0;

                String mossa;

                do {
                    System.out.println(tabellone.toString());

                    System.out.println("-- TURNO GIOCATORE N." + (turno + 1) + " --");
                    System.out.println("Lanciare dado? y/n");

                    mossa = input.nextLine();

                    if (mossa.equalsIgnoreCase("y")) {
                        int rollDado1 = r.nextInt(6) + 1;
                        int rollDado2 = r.nextInt(6) + 1;

                        int spostamento = rollDado1 + rollDado2;

                        System.out.println("Spostamento di " + spostamento + " caselle");

                        tabellone.muoviPedina(giocatori[turno], spostamento);

                        turno = (turno + 1) % nGiocatori;
                    } else if (mossa.equalsIgnoreCase("n")){
                        System.out.println("Uscita dal gioco");
                    } else {
                        System.out.println("Scelta non valida, riprova");
                    }
                } while (!mossa.equalsIgnoreCase("n"));
            }
        } while (scelta != 0);

        input.close();
    }
}