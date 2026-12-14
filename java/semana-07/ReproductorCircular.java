import java.awt.*;
import javax.swing.*;

/**
 * Semana 7 · Listas doblemente enlazadas y circulares.
 * Lista de reproducción de música hecha con una lista doblemente enlazada circular:
 * cada canción conoce la anterior y la siguiente, y la última se enlaza con la primera.
 * Siguiente, anterior, agregar, eliminar la actual y modo aleatorio.
 * Ejecutar: java ReproductorCircular.java
 */
public class ReproductorCircular extends JFrame {

    static class Nodo {
        String titulo;
        int segundos;
        Nodo anterior, siguiente;
        Nodo(String t, int s) { titulo = t; segundos = s; }
    }

    /** Lista doblemente enlazada circular. */
    static class ListaCircular {
        Nodo actual;
        int tamano;

        void agregar(String t, int s) {                // se inserta antes de "actual", es decir, al final
            Nodo n = new Nodo(t, s);
            if (actual == null) { n.siguiente = n.anterior = n; actual = n; }
            else {
                Nodo ultimo = actual.anterior;
                ultimo.siguiente = n; n.anterior = ultimo;
                n.siguiente = actual; actual.anterior = n;
            }
            tamano++;
        }

        void eliminarActual() {
            if (actual == null) return;
            if (tamano == 1) { actual = null; tamano = 0; return; }
            actual.anterior.siguiente = actual.siguiente;
            actual.siguiente.anterior = actual.anterior;
            actual = actual.siguiente;
            tamano--;
        }

        void siguiente() { if (actual != null) actual = actual.siguiente; }
        void anterior() { if (actual != null) actual = actual.anterior; }
    }

    final ListaCircular lista = new ListaCircular();
    final Lienzo lienzo = new Lienzo();
    final JLabel ahora = new JLabel(" ", SwingConstants.CENTER);
    final JProgressBar barra = new JProgressBar();
    int transcurrido;
    final Timer reloj = new Timer(60, e -> tic());

    ReproductorCircular() {
        super("Semana 7 · Reproductor con lista doble circular");
        String[][] canciones = {{"Intro", "95"}, {"Recorrido", "180"}, {"Nodo perdido", "205"}, {"Puntero nulo", "150"},
                                {"Vuelta completa", "240"}, {"Doble enlace", "172"}, {"Circular", "199"}};
        for (String[] c : canciones) lista.agregar(c[0], Integer.parseInt(c[1]));
        JPanel controles = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        JButton ant = new JButton("⏮ Anterior"), play = new JButton("⏯ Reproducir/Pausa"), sig = new JButton("Siguiente ⏭"),
                agr = new JButton("Agregar"), eli = new JButton("Eliminar actual"), azar = new JButton("Saltar al azar");
        for (JButton b : new JButton[]{ant, play, sig, agr, eli, azar}) controles.add(b);
        ant.addActionListener(e -> { lista.anterior(); transcurrido = 0; actualizar(); });
        sig.addActionListener(e -> { lista.siguiente(); transcurrido = 0; actualizar(); });
        play.addActionListener(e -> { if (reloj.isRunning()) reloj.stop(); else reloj.start(); });
        agr.addActionListener(e -> {
            String t = JOptionPane.showInputDialog(this, "Título de la canción:");
            if (t != null && !t.isBlank()) { lista.agregar(t.trim(), 120 + (int) (Math.random() * 120)); actualizar(); }
        });
        eli.addActionListener(e -> { lista.eliminarActual(); transcurrido = 0; actualizar(); });
        azar.addActionListener(e -> { int k = (int) (Math.random() * lista.tamano); for (int i = 0; i < k; i++) lista.siguiente(); transcurrido = 0; actualizar(); });
        ahora.setFont(new Font("SansSerif", Font.BOLD, 18));
        JPanel abajo = new JPanel(new BorderLayout(4, 4));
        abajo.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        abajo.add(ahora, BorderLayout.NORTH);
        abajo.add(barra, BorderLayout.CENTER);
        abajo.add(controles, BorderLayout.SOUTH);
        add(lienzo, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);
        setSize(820, 680);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        lista.siguiente(); lista.siguiente();
        transcurrido = 70;
        actualizar();
        reloj.start();
    }

    void tic() {
        if (lista.actual == null) return;
        transcurrido += 3;                              // la canción avanza más rápido que en la vida real
        if (transcurrido >= lista.actual.segundos) { lista.siguiente(); transcurrido = 0; }
        actualizar();
    }

    void actualizar() {
        if (lista.actual == null) { ahora.setText("La lista está vacía"); barra.setValue(0); lienzo.repaint(); return; }
        ahora.setText("♪ " + lista.actual.titulo + "   " + mmss(transcurrido) + " / " + mmss(lista.actual.segundos));
        barra.setMaximum(lista.actual.segundos);
        barra.setValue(transcurrido);
        lienzo.repaint();
    }

    static String mmss(int s) { return String.format("%d:%02d", s / 60, s % 60); }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int n = lista.tamano;
            if (n == 0) return;
            int cx = getWidth() / 2, cy = getHeight() / 2 + 5, r = Math.min(cx, cy) - 70;
            Point[] pts = new Point[n];
            Nodo p = lista.actual;
            for (int i = 0; i < n; i++, p = p.siguiente) {
                double ang = -Math.PI / 2 + 2 * Math.PI * i / n;
                pts[i] = new Point(cx + (int) (r * Math.cos(ang)), cy + (int) (r * Math.sin(ang)));
            }
            g.setStroke(new BasicStroke(2));
            for (int i = 0; i < n && n > 1; i++) {
                Point a = pts[i], b = pts[(i + 1) % n];
                g.setColor(new Color(0x0F7570));
                arco(g, a, b, 8);                            // siguiente
                g.setColor(new Color(0xE0A100));
                arco(g, b, a, 8);                            // anterior
            }
            p = lista.actual;
            for (int i = 0; i < n; i++, p = p.siguiente) {
                boolean act = i == 0;
                g.setColor(act ? new Color(0xC73A1F) : new Color(0xF4EFFA));
                g.fillRoundRect(pts[i].x - 62, pts[i].y - 24, 124, 48, 16, 16);
                g.setColor(new Color(0x4B1F7E));
                g.drawRoundRect(pts[i].x - 62, pts[i].y - 24, 124, 48, 16, 16);
                g.setColor(act ? Color.WHITE : new Color(0x4B1F7E));
                g.setFont(new Font("SansSerif", Font.BOLD, 13));
                String t = p.titulo.length() > 15 ? p.titulo.substring(0, 14) + "…" : p.titulo;
                g.drawString(t, pts[i].x - g.getFontMetrics().stringWidth(t) / 2, pts[i].y - 2);
                g.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g.drawString(mmss(p.segundos), pts[i].x - 12, pts[i].y + 14);
            }
            g.setColor(Color.DARK_GRAY);
            g.setFont(new Font("SansSerif", Font.PLAIN, 13));
            g.setColor(new Color(0x0F7570)); g.drawString("━ siguiente", 14, 22);
            g.setColor(new Color(0xE0A100)); g.drawString("━ anterior", 14, 40);
            g.setColor(new Color(0xC73A1F)); g.drawString("■ actual", 14, 58);
        }

        void arco(Graphics2D g, Point a, Point b, int desvio) {
            double dx = b.x - a.x, dy = b.y - a.y, len = Math.hypot(dx, dy);
            double nx = -dy / len * desvio, ny = dx / len * desvio;
            int x1 = (int) (a.x + dx * 0.32 + nx), y1 = (int) (a.y + dy * 0.32 + ny), x2 = (int) (a.x + dx * 0.68 + nx), y2 = (int) (a.y + dy * 0.68 + ny);
            g.drawLine(x1, y1, x2, y2);
            double ang = Math.atan2(y2 - y1, x2 - x1);
            g.fillPolygon(new int[]{x2, (int) (x2 - 9 * Math.cos(ang - 0.45)), (int) (x2 - 9 * Math.cos(ang + 0.45))},
                          new int[]{y2, (int) (y2 - 9 * Math.sin(ang - 0.45)), (int) (y2 - 9 * Math.sin(ang + 0.45))}, 3);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ReproductorCircular().setVisible(true));
    }
}
