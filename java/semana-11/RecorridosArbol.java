import java.awt.*;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import javax.swing.*;

/**
 * Semana 11 · Árboles: conceptos y recorridos.
 * Un árbol de expresión aritmética: las hojas son números y los nodos internos operadores.
 * Anima los recorridos preorden, inorden, postorden y por niveles, y evalúa la expresión
 * recursivamente. Muestra altura, número de nodos y de hojas.
 * Ejecutar: java RecorridosArbol.java
 */
public class RecorridosArbol extends JFrame {

    static class Nodo {
        String valor;
        Nodo izq, der;
        int x, y;
        Nodo(String v, Nodo i, Nodo d) { valor = v; izq = i; der = d; }
        Nodo(String v) { this(v, null, null); }
    }

    // (8 - 3) * (2 + 4 / 2) + 6
    final Nodo raiz = new Nodo("+",
            new Nodo("*", new Nodo("-", new Nodo("8"), new Nodo("3")), new Nodo("+", new Nodo("2"), new Nodo("/", new Nodo("4"), new Nodo("2")))),
            new Nodo("6"));
    final List<Nodo> orden = new ArrayList<>();
    int visibles;
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    Timer reloj;

    RecorridosArbol() {
        super("Semana 11 · Recorridos de un árbol de expresión");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        String[] nombres = {"Preorden", "Inorden", "Postorden", "Por niveles"};
        for (int k = 0; k < 4; k++) {
            JButton b = new JButton(nombres[k]);
            int t = k;
            b.addActionListener(e -> recorrer(t));
            arriba.add(b);
        }
        JButton eval = new JButton("Evaluar");
        eval.addActionListener(e -> info.setText("Valor de la expresión = " + evaluar(raiz) + " (se evalúa en postorden: primero los hijos, luego el operador)"));
        arriba.add(eval);
        info.setFont(new Font("Consolas", Font.BOLD, 15));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(900, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        recorrer(1);
    }

    void preorden(Nodo n) { if (n == null) return; orden.add(n); preorden(n.izq); preorden(n.der); }
    void inorden(Nodo n) { if (n == null) return; inorden(n.izq); orden.add(n); inorden(n.der); }
    void postorden(Nodo n) { if (n == null) return; postorden(n.izq); postorden(n.der); orden.add(n); }
    void niveles(Nodo r) {
        Queue<Nodo> q = new ArrayDeque<>();
        q.add(r);
        while (!q.isEmpty()) { Nodo n = q.poll(); orden.add(n); if (n.izq != null) q.add(n.izq); if (n.der != null) q.add(n.der); }
    }

    static double evaluar(Nodo n) {
        if (n.izq == null) return Double.parseDouble(n.valor);
        double a = evaluar(n.izq), b = evaluar(n.der);
        return switch (n.valor) { case "+" -> a + b; case "-" -> a - b; case "*" -> a * b; default -> a / b; };
    }

    static int altura(Nodo n) { return n == null ? 0 : 1 + Math.max(altura(n.izq), altura(n.der)); }
    static int nodos(Nodo n) { return n == null ? 0 : 1 + nodos(n.izq) + nodos(n.der); }
    static int hojas(Nodo n) { return n == null ? 0 : n.izq == null && n.der == null ? 1 : hojas(n.izq) + hojas(n.der); }

    void recorrer(int tipo) {
        if (reloj != null) reloj.stop();
        orden.clear();
        switch (tipo) { case 0 -> preorden(raiz); case 1 -> inorden(raiz); case 2 -> postorden(raiz); default -> niveles(raiz); }
        String nombre = new String[]{"Preorden (raíz, izq, der)", "Inorden (izq, raíz, der)", "Postorden (izq, der, raíz)", "Por niveles (con una cola)"}[tipo];
        visibles = 0;
        reloj = new Timer(450, e -> {
            visibles++;
            StringBuilder s = new StringBuilder(nombre + ": ");
            for (int i = 0; i < visibles; i++) s.append(orden.get(i).valor).append(' ');
            info.setText(s.toString());
            lienzo.repaint();
            if (visibles >= orden.size()) reloj.stop();
        });
        reloj.start();
    }

    class Lienzo extends JPanel {
        void ubicar(Nodo n, int x1, int x2, int y) {
            if (n == null) return;
            n.x = (x1 + x2) / 2; n.y = y;
            ubicar(n.izq, x1, n.x, y + 85);
            ubicar(n.der, n.x, x2, y + 85);
        }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            ubicar(raiz, 0, getWidth() - 200, 50);
            aristas(g, raiz);
            List<Nodo> vistos = orden.subList(0, Math.min(visibles, orden.size()));
            dibujar(g, raiz, vistos);
            g.setColor(new Color(0x4B1F7E));
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            int x = getWidth() - 190;
            g.drawString("Altura: " + altura(raiz), x, 60);
            g.drawString("Nodos: " + nodos(raiz), x, 85);
            g.drawString("Hojas: " + hojas(raiz), x, 110);
            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g.drawString("Expresión:", x, 150);
            g.drawString("(8 − 3) × (2 + 4 / 2) + 6", x, 168);
        }

        void aristas(Graphics2D g, Nodo n) {
            g.setColor(Color.GRAY);
            g.setStroke(new BasicStroke(2));
            for (Nodo h : new Nodo[]{n.izq, n.der}) if (h != null) { g.drawLine(n.x, n.y, h.x, h.y); aristas(g, h); }
        }

        void dibujar(Graphics2D g, Nodo n, List<Nodo> vistos) {
            if (n == null) return;
            int idx = vistos.indexOf(n);
            boolean ultimo = idx == vistos.size() - 1 && idx >= 0;
            g.setColor(ultimo ? new Color(0xC73A1F) : idx >= 0 ? new Color(0x0F7570) : n.izq == null ? new Color(0xF4EFFA) : new Color(0xD9C8F0));
            g.fillOval(n.x - 24, n.y - 24, 48, 48);
            g.setColor(new Color(0x4B1F7E));
            g.drawOval(n.x - 24, n.y - 24, 48, 48);
            g.setColor(idx >= 0 ? Color.WHITE : new Color(0x4B1F7E));
            g.setFont(new Font("SansSerif", Font.BOLD, 18));
            g.drawString(n.valor, n.x - g.getFontMetrics().stringWidth(n.valor) / 2, n.y + 6);
            if (idx >= 0) { g.setColor(new Color(0xC73A1F)); g.setFont(new Font("SansSerif", Font.BOLD, 12)); g.drawString(String.valueOf(idx + 1), n.x + 22, n.y - 18); }
            dibujar(g, n.izq, vistos);
            dibujar(g, n.der, vistos);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RecorridosArbol().setVisible(true));
    }
}
