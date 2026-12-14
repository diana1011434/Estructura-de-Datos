import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Semana 12 · Árboles binarios de búsqueda (ABB).
 * Inserta, busca y elimina claves en un ABB implementado desde cero. La búsqueda resalta el
 * camino recorrido; la eliminación cubre los tres casos (hoja, un hijo, dos hijos con sucesor).
 * Ejecutar: java ArbolBusquedaVisual.java
 */
public class ArbolBusquedaVisual extends JFrame {

    static class Nodo {
        int clave;
        Nodo izq, der;
        int x, y;
        Nodo(int c) { clave = c; }
    }

    Nodo raiz;
    final List<Integer> camino = new ArrayList<>();
    int encontrado = Integer.MIN_VALUE;
    final JTextField valor = new JTextField("40", 4);
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();

    ArbolBusquedaVisual() {
        super("Semana 12 · Árbol binario de búsqueda");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton ins = new JButton("Insertar"), bus = new JButton("Buscar"), eli = new JButton("Eliminar"),
                azar = new JButton("Insertar 5 al azar"), limpiar = new JButton("Vaciar");
        arriba.add(new JLabel("Clave:")); arriba.add(valor);
        for (JButton b : new JButton[]{ins, bus, eli, azar, limpiar}) arriba.add(b);
        ins.addActionListener(e -> { Integer v = leer(); if (v != null) { raiz = insertar(raiz, v); actualizar("insertar(" + v + ")"); } });
        bus.addActionListener(e -> { Integer v = leer(); if (v != null) buscar(v); });
        eli.addActionListener(e -> { Integer v = leer(); if (v != null) { raiz = eliminar(raiz, v); actualizar("eliminar(" + v + ")"); } });
        azar.addActionListener(e -> { for (int i = 0; i < 5; i++) raiz = insertar(raiz, 1 + (int) (Math.random() * 99)); actualizar("5 claves al azar"); });
        limpiar.addActionListener(e -> { raiz = null; actualizar("Árbol vacío"); });
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(1000, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 85, 35, 45, 65, 90}) raiz = insertar(raiz, v);
        buscar(45);
    }

    Integer leer() { try { return Integer.parseInt(valor.getText().trim()); } catch (NumberFormatException e) { info.setText("Escribe un entero."); return null; } }

    Nodo insertar(Nodo n, int c) {
        if (n == null) return new Nodo(c);
        if (c < n.clave) n.izq = insertar(n.izq, c);
        else if (c > n.clave) n.der = insertar(n.der, c);     // los repetidos se ignoran
        return n;
    }

    void buscar(int c) {
        camino.clear();
        encontrado = Integer.MIN_VALUE;
        Nodo n = raiz;
        while (n != null) {
            camino.add(n.clave);
            if (c == n.clave) { encontrado = c; break; }
            n = c < n.clave ? n.izq : n.der;
        }
        info.setText(encontrado == c ? "Encontrado " + c + " visitando " + camino.size() + " nodos: " + camino
                                     : c + " no está. Camino: " + camino);
        lienzo.repaint();
    }

    Nodo eliminar(Nodo n, int c) {
        if (n == null) return null;
        if (c < n.clave) n.izq = eliminar(n.izq, c);
        else if (c > n.clave) n.der = eliminar(n.der, c);
        else {
            if (n.izq == null) return n.der;               // hoja o solo hijo derecho
            if (n.der == null) return n.izq;               // solo hijo izquierdo
            Nodo s = n.der;                                // dos hijos: sucesor = mínimo del subárbol derecho
            while (s.izq != null) s = s.izq;
            n.clave = s.clave;
            n.der = eliminar(n.der, s.clave);
        }
        return n;
    }

    void inorden(Nodo n, StringBuilder s) { if (n == null) return; inorden(n.izq, s); s.append(n.clave).append(' '); inorden(n.der, s); }

    static int altura(Nodo n) { return n == null ? 0 : 1 + Math.max(altura(n.izq), altura(n.der)); }

    void actualizar(String accion) {
        camino.clear();
        encontrado = Integer.MIN_VALUE;
        StringBuilder s = new StringBuilder();
        inorden(raiz, s);
        info.setText(accion + " · altura " + altura(raiz) + " · inorden (sale ordenado): " + s);
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        void ubicar(Nodo n, int x1, int x2, int y) {
            if (n == null) return;
            n.x = (x1 + x2) / 2; n.y = y;
            ubicar(n.izq, x1, n.x, y + 70);
            ubicar(n.der, n.x, x2, y + 70);
        }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (raiz == null) return;
            ubicar(raiz, 0, getWidth(), 40);
            dibujar(g, raiz);
        }

        void dibujar(Graphics2D g, Nodo n) {
            for (Nodo h : new Nodo[]{n.izq, n.der})
                if (h != null) {
                    boolean enCamino = camino.contains(n.clave) && camino.contains(h.clave);
                    g.setColor(enCamino ? new Color(0xC73A1F) : Color.GRAY);
                    g.setStroke(new BasicStroke(enCamino ? 4 : 2));
                    g.drawLine(n.x, n.y, h.x, h.y);
                    dibujar(g, h);
                }
            boolean es = n.clave == encontrado, visto = camino.contains(n.clave);
            g.setColor(es ? new Color(0x0F7570) : visto ? new Color(0xC73A1F) : new Color(0xF4EFFA));
            g.fillOval(n.x - 22, n.y - 22, 44, 44);
            g.setColor(new Color(0x4B1F7E));
            g.setStroke(new BasicStroke(2));
            g.drawOval(n.x - 22, n.y - 22, 44, 44);
            g.setColor(es || visto ? Color.WHITE : new Color(0x4B1F7E));
            g.setFont(new Font("SansSerif", Font.BOLD, 16));
            String s = String.valueOf(n.clave);
            g.drawString(s, n.x - g.getFontMetrics().stringWidth(s) / 2, n.y + 6);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ArbolBusquedaVisual().setVisible(true));
    }
}
