public class Area {
    private Casella[][] caselle;
    private boolean[][] merged;   // impedisce doppio merge per mossa
    private int bordo = 0;
    private int punteggio = 0;

    public Area() {
        caselle = new Casella[4][4];
        merged  = new boolean[4][4];
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                caselle[i][j] = new Casella();
    }

    public int getPunteggio() { return punteggio; }
    public void resetPunteggio() { punteggio = 0; }
    public Casella[][] getCaselle() { return caselle; }
    public void setCaselle(Casella[][] caselle) { this.caselle = caselle; }

    // ── Inserisce una tessera 2 (75%) o 4 (25%) in cella vuota casuale ──────
    public void nuova() {
        boolean hasEmpty = false;
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                if (caselle[i][j].getValore() == 0) { hasEmpty = true; break; }
        if (!hasEmpty) return;

        int k = (int)(Math.random() * 4);
        boolean flag = true;
        while (flag) {
            int i = (int)(Math.random() * 4);
            int j = (int)(Math.random() * 4);
            if (caselle[i][j].getValore() == 0) {
                caselle[i][j].setValore(k == 3 ? 4 : 2);
                flag = false;
            }
        }
    }

    // ── Game over: griglia piena e nessuna coppia adiacente ─────────────────
    public boolean isGameOver() {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                if (caselle[i][j].getValore() == 0) return false;
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 3; j++)
                if (caselle[i][j].getValore() == caselle[i][j+1].getValore()) return false;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 4; j++)
                if (caselle[i][j].getValore() == caselle[i+1][j].getValore()) return false;
        return true;
    }

    // ── Vittoria: c'è una tessera 2048 ──────────────────────────────────────
    public boolean hasWon() {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                if (caselle[i][j].getValore() == 2048) return true;
        return false;
    }

    // ── Reset flag merged prima di ogni mossa ───────────────────────────────
    private void resetMerged() {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                merged[i][j] = false;
    }

    // ── Mosse ────────────────────────────────────────────────────────────────
    void su() {
        resetMerged();
        for (int i = 0; i < 4; i++) {
            bordo = 0;
            for (int j = 0; j < 4; j++)
                if (caselle[j][i].getValore() != 0)
                    spostaSu(j, i);
        }
    }

    void giu() {
        resetMerged();
        for (int i = 0; i < 4; i++) {
            bordo = 3;
            for (int j = 3; j >= 0; j--)
                if (caselle[j][i].getValore() != 0)
                    spostaGiu(j, i);
        }
    }

    void sinistra() {
        resetMerged();
        for (int i = 0; i < 4; i++) {
            bordo = 0;
            for (int j = 0; j < 4; j++)
                if (caselle[i][j].getValore() != 0)
                    spostaSinistra(i, j);
        }
    }

    void destra() {
        resetMerged();
        for (int i = 0; i < 4; i++) {
            bordo = 3;
            for (int j = 3; j >= 0; j--)
                if (caselle[i][j].getValore() != 0)
                    spostaDestra(i, j);
        }
    }

    // ── Logica spostamento (con merged flag e punteggio) ─────────────────────
    private void spostaSu(int j, int i) {
        Casella prima = caselle[bordo][i];
        Casella dopo  = caselle[j][i];
        if (prima.getValore() == 0) {
            if (bordo < j) { prima.setValore(dopo.getValore()); dopo.setValore(0); }
        } else if (prima.getValore() == dopo.getValore() && !merged[bordo][i]) {
            if (bordo < j) {
                int val = prima.getValore() * 2;
                prima.setValore(val);
                dopo.setValore(0);
                merged[bordo][i] = true;
                punteggio += val;
            }
        } else {
            bordo++;
            spostaSu(j, i);
        }
    }

    private void spostaGiu(int j, int i) {
        Casella prima = caselle[bordo][i];
        Casella dopo  = caselle[j][i];
        if (prima.getValore() == 0) {
            if (bordo > j) { prima.setValore(dopo.getValore()); dopo.setValore(0); }
        } else if (prima.getValore() == dopo.getValore() && !merged[bordo][i]) {
            if (bordo > j) {
                int val = prima.getValore() * 2;
                prima.setValore(val);
                dopo.setValore(0);
                merged[bordo][i] = true;
                punteggio += val;
            }
        } else {
            bordo--;
            spostaGiu(j, i);
        }
    }

    private void spostaSinistra(int i, int j) {
        Casella prima = caselle[i][bordo];
        Casella dopo  = caselle[i][j];
        if (prima.getValore() == 0) {
            if (bordo < j) { prima.setValore(dopo.getValore()); dopo.setValore(0); }
        } else if (prima.getValore() == dopo.getValore() && !merged[i][bordo]) {
            if (bordo < j) {
                int val = prima.getValore() * 2;
                prima.setValore(val);
                dopo.setValore(0);
                merged[i][bordo] = true;
                punteggio += val;
            }
        } else {
            bordo++;
            spostaSinistra(i, j);
        }
    }

    private void spostaDestra(int i, int j) {
        Casella prima = caselle[i][bordo];
        Casella dopo  = caselle[i][j];
        if (prima.getValore() == 0) {
            if (bordo > j) { prima.setValore(dopo.getValore()); dopo.setValore(0); }
        } else if (prima.getValore() == dopo.getValore() && !merged[i][bordo]) {
            if (bordo > j) {
                int val = prima.getValore() * 2;
                prima.setValore(val);
                dopo.setValore(0);
                merged[i][bordo] = true;
                punteggio += val;
            }
        } else {
            bordo--;
            spostaDestra(i, j);
        }
    }
}