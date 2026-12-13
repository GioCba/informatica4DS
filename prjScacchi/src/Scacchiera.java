public class Scacchiera {
    private Pedina[][] board;
    private int orientazione;

    Scacchiera(int orientazione) {
        // Orientazione == 0 -> scacchiera per scacchi (bianco in alto sx)
        // Orientazione == 1 -> scacchiera per dama (nero in alto sx)
        if (orientazione == 1 || orientazione == 0) {
            this.orientazione = orientazione;
        }

        board = new Pedina[8][8];
    }

    public void aggiungiPezzo(Pedina p) {
        CoordScacchiera coord = (CoordScacchiera)p.getPosizione();
        int riga = coord.getRiga();
        int colonna = coord.getColonna();

        if (riga < 0 || riga > 7 || colonna < 0 || colonna > 7) {
            throw new IllegalArgumentException("Coordinate non valide");
        }

        if (board[riga][colonna] != null) {
            throw new RuntimeException("Casella occupata");
        }

        board[riga][colonna] = p;
    }

    @Override
    public String toString() {
        String res = "";
        for (int i = 0; i < board.length; i++) {
            res += "\n";
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] != null) {
                    if (orientazione == 0) {
                        if (board[i][j] instanceof PezzoScacchi s) {
                            if (board[i][j] instanceof Pedone p) {
                                res += p.getPGN() + " ";
                            } else {
                                res += s.getPGN() + "  ";
                            }
                        }
                    } else {
                        res += board[i][j].getSimbolo() + "  ";
                    }

                } else {
                    if (orientazione == 0) {
                        if (i % 2 == 0 && j % 2 == 0) {
                            res += "#  ";
                        } else if (i % 2 == 0 && j % 2 == 1) {
                            res += ".  ";
                        }

                        if (i % 2 == 1 && j % 2 == 0) {
                            res += ".  ";
                        } else if (i % 2 == 1 && j % 2 == 1) {
                            res += "#  ";
                        }
                    } else {
                        if (i % 2 == 0 && j % 2 == 0) {
                            res += ".  ";
                        } else if (i % 2 == 0 && j % 2 == 1) {
                            res += "#  ";
                        }

                        if (i % 2 == 1 && j % 2 == 0) {
                            res += "#  ";
                        } else if (i % 2 == 1 && j % 2 == 1) {
                            res += ".  ";
                        }
                    }
                }
            }
        }

        return res;
    }
}
