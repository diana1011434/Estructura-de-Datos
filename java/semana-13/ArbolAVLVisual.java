import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Semana 13 · Árboles balanceados AVL.
 * Inserta claves en un árbol AVL: después de cada inserción se recalculan las alturas y,
 * si un nodo queda con factor de balance 2 o −2, se aplica la rotación que corresponde
 * (simple a la derecha, simple a la izquierda, doble izquierda-derecha o derecha-izquierda).
 * Al lado se muestra el ABB sin balancear con las mismas claves, para comparar alturas.
 * Ejecutar: java ArbolAVLVisual.java
 */
public class ArbolAVLVisual extends JFrame {

    static class Nodo {
        int clave, altura = 1;
        Nodo izq, der;
        int x, y;
        Nodo(int c) { clave = c; }
    }

    Nodo avl, abb;
    final List<String> rotaciones = new ArrayList<>();
    final DefaultListModel<String> registro = new DefaultListModel<>();
    final JTextField valor = new JTextField("10", 4);
    final Lienzo lienzo = new Lienzo();

    ArbolAVLVisual() {
        super("Semana 13 · Árbol AVL frente a ABB sin balancear");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton ins = new JButton("Insertar"), sec = new JButton("Insertar 1..10 en orden"), vaciar = new JButton("Vaciar");
        arriba.add(new JLabel("Clave:")); arriba.add(valor); arriba.add(ins); arriba.add(sec); arriba.add(vaciar);
        ins.addActionListener(e -> { try { agregar(Integer.parseInt(valor.getText().trim())); } catch (NumberFormatException ex) { registro.addElement("Escribe un entero"); } });
        sec.addActionListener(e -> { avl = abb = null; registro.clear(); for (int i = 1; i <= 10; i++) agregar(i); });
        vaciar.addActionListener(e -> { avl = abb = null; registro.clear(); lienzo.repaint(); });
        JList<String> lista = new JList<>(registro);
        lista.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane sp = new JScrollPane(lista);
        sp.setPreferredSize(new Dimension(250, 300));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(sp, BorderLayout.EAST);
        setSize(1180, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        for (int v : new int[]{30, 20, 10, 40, 50, 25, 22, 5, 4, 60}) agregar(v);
    }

    void agregar(int c) {
        rotaciones.clear();
        avl = insertar(avl, c);
        abb = insertarABB(abb, c);
        registro.addElement("insertar(" + c + ")" + (rotaciones.isEmpty() ? "" : " → " + String.join(", ", rotaciones)));
        lienzo.repaint();
    }

    static int h(Nodo n) { return n == null ? 0 : n.altura; }
    static int fb(Nodo n) { return n == null ? 0 : h(n.izq) - h(n.der); }
    static void actualizar(Nodo n) { n.altura = 1 + Math.max(h(n.izq), h(n.der)); }

    Nodo rotarDerecha(Nodo y) {
        Nodo x = y.izq;
        y.izq = x.der; x.der = y;
        actualizar(y); actualizar(x);
        return x;
    }

    Nodo rotarIzquierda(Nodo x) {
        Nodo y = x.der;
        x.der = y.izq; y.izq = x;
        actualizar(x); actualizar(y);
        return y;
    }

    Nodo insertar(Nodo n, int c) {
        if (n == null) return new Nodo(c);
        if (c < n.clave) n.izq = insertar(n.izq, c);
        else if (c > n.clave) n.der = insertar(n.der, c);
        else return n;
        actualizar(n);
        int b = fb(n);
        if (b > 1 && c < n.izq.clave) { rotaciones.add("rotación derecha en " + n.clave); return rotarDerecha(n); }
        if (b < -1 && c > n.der.clave) { rotaciones.add("rotación izquierda en " + n.clave); return rotarIzquierda(n); }
        if (b > 1) { rotaciones.add("doble izq-der en " + n.clave); n.izq = rotarIzquierda(n.izq); return rotarDerecha(n); }
        if (b < -1) { rotaciones.add("doble der-izq en " + n.clave); n.der = rotarDerecha(n.der); return rotarIzquierda(n); }
        return n;
    }

    Nodo insertarABB(Nodo n, int c) {
        if (n == null) return new Nodo(c);
        if (c < n.clave) n.izq = insertarABB(n.izq, c);
        else if (c > n.clave) n.der = insertarABB(n.der, c);
        actualizar(n);
        return n;
    }

    class Lienzo extends JPanel {
        void ubicar(Nodo n, int x1, int x2, int y, int dy) {
            if (n == null) return;
            n.x = (x1 + x2) / 2; n.y = y;
            ubicar(n.izq, x1, n.x, y + dy, dy);
            ubicar(n.der, n.x, x2, y + dy, dy);
        }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int mitad = getWidth() * 3 / 5;
            g.setColor(new Color(0x4B1F7E));
            g.setFont(new Font("SansSerif", Font.BOLD, 15));
            g.drawString("AVL · altura " + h(avl), 14, 22);
            g.drawString("ABB sin balancear · altura " + h(abb), mitad + 14, 22);
            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(mitad, 0, mitad, getHeight());
            ubicar(avl, 0, mitad, 60, 70);
            ubicar(abb, mitad, getWidth(), 60, Math.max(24, (getHeight() - 90) / Math.max(1, h(abb))));
            dibujar(g, avl, true, 20);
            dibujar(g, abb, false, 14);
        }

        void dibujar(Graphics2D g, Nodo n, boolean conFb, int r) {
            if (n == null) return;
            g.setColor(Color.GRAY);
            g.setStroke(new BasicStroke(2));
            for (Nodo c : new Nodo[]{n.izq, n.der}) if (c != null) { g.drawLine(n.x, n.y, c.x, c.y); dibujar(g, c, conFb, r); }
            int b = fb(n);
            g.setColor(Math.abs(b) <= 1 ? new Color(0xF4EFFA) : new Color(0xFDE4DE));
            g.fillOval(n.x - r, n.y - r, 2 * r, 2 * r);
            g.setColor(new Color(0x4B1F7E));
            g.drawOval(n.x - r, n.y - r, 2 * r, 2 * r);
            g.setFont(new Font("SansSerif", Font.BOLD, r > 16 ? 15 : 11));
            String s = String.valueOf(n.clave);
            g.drawString(s, n.x - g.getFontMetrics().stringWidth(s) / 2, n.y + 5);
            if (conFb) {
                g.setFont(new Font("SansSerif", Font.BOLD, 11));
                g.setColor(b == 0 ? new Color(0x0F7570) : new Color(0xE07A1F));
                g.drawString((b > 0 ? "+" : "") + b, n.x + r - 2, n.y - r + 4);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ArbolAVLVisual().setVisible(true));
    }
}
