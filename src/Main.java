import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Main extends JFrame implements KeyListener {

    private JButton[][] tessere = new JButton[4][4];
    private Area area;
    private JPanel contenitore;
    private Salvataggio salva = new Salvataggio();

    // ── Pannello superiore ───────────────────────────────────────────────────
    private JLabel labelPunteggio = new JLabel("Punteggio: 0");
    private JButton btnNuova      = new JButton("Nuova Partita");

    private boolean vinto = false;   // mostra msg vittoria solo una volta

    public Main() {
        setSize(450, 500);
        setTitle("2048 IVSA");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // ── Salvataggio alla chiusura ────────────────────────────────────────
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) {
                salva.scrivi(area.getCaselle());
                System.exit(0);
            }
        });

        // ── Pannello top ─────────────────────────────────────────────────────
        JPanel top = new JPanel(new BorderLayout());
        labelPunteggio.setFont(new Font("Arial", Font.BOLD, 16));
        top.add(labelPunteggio, BorderLayout.WEST);
        top.add(btnNuova,       BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        btnNuova.addActionListener(e -> nuovaPartita());

        // ── Griglia ──────────────────────────────────────────────────────────
        contenitore = new JPanel(new GridLayout(4, 4, 2, 2));
        add(contenitore, BorderLayout.CENTER);

        setFocusable(true);
        addKeyListener(this);

        // ── Carica o inizia ──────────────────────────────────────────────────
        area = new Area();
        Casella[][] caselle = salva.leggi();
        if (caselle == null) {
            creaBottoni();
            area.nuova();
            area.nuova();
        } else {
            creaBottoni();
            area.setCaselle(caselle);
        }
        associa();
        setVisible(true);
    }

    // ── Crea i 16 bottoni (una volta sola o dopo removeAll) ──────────────────
    private void creaBottoni() {
        contenitore.removeAll();
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++) {
                tessere[i][j] = new JButton();
                tessere[i][j].setFont(new Font("Arial", Font.BOLD, 22));
                tessere[i][j].setBorderPainted(false);
                tessere[i][j].setOpaque(true);
                contenitore.add(tessere[i][j]);
            }
    }

    // ── Nuova partita ────────────────────────────────────────────────────────
    private void nuovaPartita() {
        area = new Area();
        vinto = false;
        creaBottoni();
        area.nuova();
        area.nuova();
        associa();
        contenitore.revalidate();
        contenitore.repaint();
        requestFocus();
    }

    // ── Aggiorna la view dopo ogni mossa ─────────────────────────────────────
    private void associa() {
        Casella[][] c = area.getCaselle();
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++) {
                tessere[i][j].setText(c[i][j].toString());
                tessere[i][j].setBackground(c[i][j].getColore());
                tessere[i][j].setForeground(
                        c[i][j].getValore() >= 8 ? Color.WHITE : Color.DARK_GRAY);
            }
        labelPunteggio.setText("Punteggio: " + area.getPunteggio());
        repaint();
    }

    // ── Gestione input ────────────────────────────────────────────────────────
    @Override public void keyTyped(KeyEvent e)    {}
    @Override public void keyReleased(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        boolean mossaValida = false;
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:    area.su();       mossaValida = true; break;
            case KeyEvent.VK_DOWN:  area.giu();      mossaValida = true; break;
            case KeyEvent.VK_LEFT:  area.sinistra(); mossaValida = true; break;
            case KeyEvent.VK_RIGHT: area.destra();   mossaValida = true; break;
        }
        if (!mossaValida) return;

        area.nuova();
        associa();

        // ── Vittoria ─────────────────────────────────────────────────────────
        if (!vinto && area.hasWon()) {
            vinto = true;
            JOptionPane.showMessageDialog(this,
                    "🎉 Hai raggiunto 2048! Continua a giocare.",
                    "Vittoria!", JOptionPane.INFORMATION_MESSAGE);
        }

        // ── Game over ─────────────────────────────────────────────────────────
        if (area.isGameOver()) {
            JOptionPane.showMessageDialog(this,
                    "😢 Nessuna mossa disponibile!\nPunteggio finale: " + area.getPunteggio(),
                    "Game Over", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) { new Main(); }
}