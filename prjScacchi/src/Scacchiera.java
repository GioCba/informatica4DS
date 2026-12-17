public class Scacchiera implements IsBoard {
    private Pedina[][] board;
    private int turno;

    Scacchiera() {
        board = new Pedina[8][8];
        turno = 0;
    }

    public int getTurno() {
        return turno;
    }

    @Override
    public void aggiungiPedina(IsPedina p) {
        CoordScacchiera coord = (CoordScacchiera)p.getCoord();
        int riga = coord.getRiga();
        int colonna = coord.getColonna();

        if (riga < 0 || riga > 7 || colonna < 0 || colonna > 7) {
            throw new IllegalArgumentException("Coordinate non valide");
        }

        if (board[riga][colonna] != null) {
            throw new RuntimeException("Casella occupata");
        }

        board[riga][colonna] = (Pedina) p;
    }

    @Override
    public boolean isInside(IsCoord coord) {
        if (!(coord instanceof CoordScacchiera c)) {
            throw new IllegalArgumentException("Coordinate non valide per la scacchiera");
        }
        return c.getRiga() >= 0 && c.getRiga() < 8 && c.getColonna() >= 0 && c.getColonna() < 8;
    }

    private boolean isLegalAndSafeMove(PezzoScacchi p, int fromR, int fromC, int toR, int toC, int coloreRe) {
        if (fromR == toR && fromC == toC) {
            return false;
        }

        Pedina target = board[toR][toC];
        if (target instanceof PezzoScacchi destPiece && destPiece.getColore() == coloreRe) {
            return false;
        }

        CoordScacchiera dest = new CoordScacchiera(toR, toC);
        if (!p.mossaLegale(dest)) {
            return false;
        }

        if (p instanceof Pedone) {
            boolean forwardCapture = (toC == fromC && target != null);
            boolean invalidDiagonal = (toC != fromC && (target == null || !(target instanceof PezzoScacchi enemy) || enemy.getColore() == coloreRe));
            if (forwardCapture || invalidDiagonal) {
                return false;
            }
        }

        if (!(p instanceof Cavallo) && !percorsoLibero(fromR, fromC, toR, toC)) {
            return false;
        }

        return isSafeAfterSimulatedMove(p, fromR, fromC, toR, toC, dest, target, coloreRe);
    }

    private boolean isSafeAfterSimulatedMove(PezzoScacchi p, int fromR, int fromC, int toR, int toC, CoordScacchiera dest, Pedina target, int coloreRe) {
        CoordScacchiera oldPos = (CoordScacchiera) p.getCoord();

        board[fromR][fromC] = null;
        board[toR][toC] = p;
        p.setPosizione(dest);

        try {
            return !sottoScacco(coloreRe);
        } finally {
            p.setPosizione(oldPos);
            board[fromR][fromC] = p;
            board[toR][toC] = target;
        }
    }

    public boolean isStalemate(int coloreRe) {
        if (sottoScacco(coloreRe)) {
            return false;
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] != null) {
                    if (board[i][j] instanceof PezzoScacchi p && p.getColore() == coloreRe) {
                        for (int r = 0; r < board.length; r++) {
                            for (int c = 0; c < board.length; c++) {
                                if (isLegalAndSafeMove(p, i, j, r, c, coloreRe)) return false;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    public boolean isCheckmate(int coloreRe) {
        if (!sottoScacco(coloreRe)) {
            return false;
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] != null) {
                    if (board[i][j] instanceof PezzoScacchi p && p.getColore() == coloreRe) {
                        for (int r = 0; r < board.length; r++) {
                            for (int c = 0; c < board.length; c++) {
                                if (isLegalAndSafeMove(p, i, j, r, c, coloreRe)) return false;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    public CoordScacchiera trovaRe(int coloreRe) {
        CoordScacchiera coordRe = null;

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] instanceof Re r && r.getColore() == coloreRe) {
                    coordRe = (CoordScacchiera) board[i][j].getCoord();
                }
            }
        }

        if (coordRe != null) {
            return coordRe;
        } else {
            throw new IllegalArgumentException("Re non trovato");
        }
    }

    private boolean attaccaCasella(PezzoScacchi p, int fromR, int fromC, int targetR, int targetC) {
        CoordScacchiera target = new CoordScacchiera(targetR, targetC);

        if (p instanceof Pedone) {
            int dir = (p.getColore() == 0) ? 1 : -1;
            return Math.abs(targetC - fromC) == 1 && (targetR - fromR) == dir;
        }

        if (!p.mossaLegale(target)) {
            return false;
        }

        if (p instanceof Cavallo) {
            return true;
        }

        return percorsoLibero(fromR, fromC, targetR, targetC);
    }

    public boolean sottoScacco(int coloreRe) {
        CoordScacchiera rePos = trovaRe(coloreRe);

        int reRow = rePos.getRiga();
        int reCol = rePos.getColonna();

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (board[r][c] instanceof PezzoScacchi p) {
                    if (p.getColore() == coloreRe) {
                        continue;
                    }
                    if (attaccaCasella(p, r, c, reRow, reCol)) {
                        return true;
                    }
                }

            }
        }
        return false;
    }

    public void castle(int colore, CoordScacchiera destination) {
        CoordScacchiera re = trovaRe(colore);
        int fromRow = re.getRiga();
        int fromCol = re.getColonna();
        int destCol = destination.getColonna();
        int destRow = destination.getRiga();

        int direction = Integer.signum(destCol - fromCol);

        Torre t = null;

        try {
          t = direction > 0 ? (Torre) board[destRow][7] : (Torre) board[destRow][0];
        } catch (Exception e) {
            throw new IllegalArgumentException("Torre non presente nella casella");
        }

        if (t == null) {
            throw new IllegalArgumentException("Casella vuota");
        }

        Re r = (Re) board[re.getRiga()][re.getColonna()];
        int rookCol = (direction > 0) ? 7 : 0;

        if (!r.isFirstMove() || !t.isFirstMove() || t.getColore() != colore) {
            throw new IllegalArgumentException("Arrocco non possibile");
        }
        if (sottoScacco(colore) || !percorsoLibero(fromRow, fromCol, destRow, rookCol)) {
            throw new IllegalArgumentException("Arrocco non possibile");
        }

        CoordScacchiera startPos = new CoordScacchiera(fromRow, fromCol);
        board[fromRow][fromCol] = null;

        if (direction > 0) {
            for (int i = fromCol + 1; i <= destCol; i++) {
                board[fromRow][i - 1] = null;
                board[fromRow][i] = r;
                r.setPosizione(new CoordScacchiera(fromRow, i));

                if (sottoScacco(colore)) {
                    board[fromRow][i] = null;
                    board[fromRow][fromCol] = r;
                    r.setPosizione(startPos);
                    throw new IllegalArgumentException("Arrocco non possibile");
                }
            }
        } else {
            for (int i = fromCol - 1; i >= destCol; i--) {
                board[fromRow][i + 1] = null;
                board[fromRow][i] = r;
                r.setPosizione(new CoordScacchiera(fromRow, i));

                if (sottoScacco(colore)) {
                    board[fromRow][i] = null;
                    board[fromRow][fromCol] = r;
                    r.setPosizione(startPos);
                    throw new IllegalArgumentException("Arrocco non possibile");
                }
            }
        }

        r.setFirstMove(false);
        t.setPosizione(new CoordScacchiera(fromRow, destCol - direction));
        t.setFirstMove(false);
        board[fromRow][rookCol] = null;
        board[fromRow][destCol - direction] = t;
    }

    public void muovi(String mossa) {
        Mossa m = ChessParser.parseMove(mossa);

        CoordScacchiera from = m.getDa();
        CoordScacchiera to = m.getA();

        int fromRow = from.getRiga();
        int fromCol = from.getColonna();
        int toRow = to.getRiga();
        int toCol = to.getColonna();

        if (!(board[fromRow][fromCol] instanceof PezzoScacchi pezzo)) {
            throw new IllegalArgumentException("Nessun pezzo nella casella di partenza");
        }

        if (pezzo.colore != turno) {
            throw new IllegalArgumentException("Turno sbagliato");
        }

        if (!pezzo.mossaLegale(to)) {
            throw new IllegalArgumentException("Mossa non legale");
        }

        if (!(pezzo instanceof Cavallo) && !percorsoLibero(fromRow, fromCol, toRow, toCol)) {
            throw new IllegalArgumentException("Percorso bloccato");
        }

        Pedina dest = board[toRow][toCol];
        if (pezzo instanceof Pedone && toCol == fromCol && dest != null) {
            throw new IllegalArgumentException("Il pedone non puo' catturare in avanti");
        }
        if (dest instanceof PezzoScacchi pezzoDest && pezzo.getColore() == pezzoDest.getColore()) {
            throw new IllegalArgumentException("Casella di arrivo occupata da un pezzo dello stesso colore");
        }

        if (pezzo instanceof Re && Math.abs(toCol - fromCol) == 2) {
            castle(turno, new CoordScacchiera(toRow, toCol));
        } else {
            CoordScacchiera vecchiaPos = (CoordScacchiera) pezzo.getCoord();
            board[toRow][toCol] = pezzo;
            board[fromRow][fromCol] = null;
            pezzo.setPosizione(to);

            if (sottoScacco(turno)) {
                board[fromRow][fromCol] = pezzo;
                board[toRow][toCol] = dest;
                pezzo.setPosizione(vecchiaPos);
                throw new IllegalArgumentException("Mossa illegale: lascia o mette il re sotto scacco");
            }

            switch (pezzo) {
                case Re r -> r.setFirstMove(false);
                case Torre t -> t.setFirstMove(false);
                case Pedone p -> p.setFirstMove(false);
                default -> {
                }
            }
        }

        turno = (turno + 1) % 2;
    }

    private boolean percorsoLibero(int fromRow, int fromCol, int toRow, int toCol) {
        int dRow = toRow - fromRow;
        int dCol = toCol - fromCol;

        boolean straight = (dRow == 0 || dCol == 0);
        boolean diagonal = (Math.abs(dRow) == Math.abs(dCol));
        if (!straight && !diagonal) {
            return false;
        }

        int stepRow = Integer.signum(dRow);
        int stepCol = Integer.signum(dCol);

        int currRow = fromRow + stepRow;
        int currCol = fromCol + stepCol;

        while (currRow != toRow || currCol != toCol) {
            if (currRow < 0 || currRow >= board.length || currCol < 0 || currCol >= board[0].length) {
                return false;
            }
            if (board[currRow][currCol] != null) {
                return false;
            }
            currRow += stepRow;
            currCol += stepCol;
        }

        return true;
    }

    @Override
    public String toString() {
        String res = "";
        for (int i = board.length-1; i >= 0; i--) {
            res += "\n";
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] != null) {
                    if (board[i][j] instanceof PezzoScacchi s) {
                        if (board[i][j] instanceof Pedone p) {
                            res += p.getPGN() + " ";
                        } else {
                            res += s.getPGN() + "  ";
                        }
                    } else {
                        res += board[i][j].getSimbolo() + "  ";
                    }

                } else {
                    boolean isCasellaNera = (i + j) % 2 == 0;
                    res += isCasellaNera ? "#  " : ".  ";
                }
            }
        }

        return res;
    }
}
