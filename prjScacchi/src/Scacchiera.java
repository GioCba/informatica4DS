public class Scacchiera {
    private Pezzo[][] board;

    Scacchiera() {
        board = new Pezzo[8][8];
    }

    public void aggiungiPezzo(Pezzo p) {
        int riga = p.getRiga();
        int colonna = p.getColonna();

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
                    if (board[i][j] instanceof Pedone p) {
                        res += p.getPGN() + " ";
                    } else {
                        res += board[i][j].getPGN() + "  ";
                    }
                } else {
                    res += ".  ";
                }
            }
        }

        return res;
    }
}
