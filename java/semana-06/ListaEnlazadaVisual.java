import java.awt.*;
import javax.swing.*;

/**
 * Semana 6 · Listas enlazadas simples.
 * Una lista enlazada simple implementada desde cero (clase Nodo con dato y siguiente).
 * Inserta al inicio, al final y en una posición, elimina y busca; los nodos y las
 * referencias se dibujan con flechas, y head queda señalado.
 * Ejecutar: java ListaEnlazadaVisual.java
 */
public class ListaEnlazadaVisual extends JFrame {

    static class Nodo {
        int dato;
        Nodo siguiente;
        Nodo(int d) { dato = d; }
    }

    /** Lista enlazada simple. */
    static class Lista {
        Nodo cabeza;
        int tamano;

        void insertarInicio(int d) { Nodo n = new Nodo(d); n.siguiente = cabeza; cabeza = n; tamano++; }

        void insertarFinal(int d) {
            Nodo n = new Nodo(d);
            if (cabeza == null) { cabeza = n; }
            else { Nodo p = cabeza; while (p.siguiente != null) p = p.siguiente; p.siguiente = n; }
            tamano++;
        }

        void insertarEn(int pos, int d) {
            if (pos <= 0 || cabeza == null) { insertarInicio(d); return; }
            Nodo p = cabeza;
            for (int i = 0; i < pos - 1 && p.siguiente != null; i++) p = p.siguiente;
            Nodo n = new Nodo(d);
            n.siguiente = p.siguiente;
            p.siguiente = n;
            tamano++;
        }

        boolean eliminar(int d) {
            if (cabeza == null) return false;
            if (cabeza.dato == d) { cabeza = cabeza.siguiente; tamano--; return true; }
            Nodo p = cabeza;
            while (p.siguiente != null && p.siguiente.dato != d) p = p.siguiente;
            if (p.siguiente == null) return false;
            p.siguiente = p.siguiente.siguiente;        // se "salta" el nodo
            tamano--;
            return true;
        }

        int buscar(int d) { int i = 0; for (Nodo p = cabeza; p != null; p = p.siguiente, i++) if (p.dato == d) return i; return -1; }

        void invertir() {
            Nodo prev = null, act = cabeza;
            while (act != null) { Nodo sig = act.siguiente; act.siguiente = prev; prev = act; act = sig; }
            cabeza = prev;
        }
    }

    final Lista lista = new Lista();
    final JTextField valor = new JTextField("33", 4), posicion = new JTextField("2", 3);
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    int resaltado = -1;

    ListaEnlazadaVisual() {
        super("Semana 6 · Lista enlazada simple");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 8));
        arriba.add(new JLabel("Valor:")); arriba.add(valor);
        arriba.add(new JLabel("Posición:")); arriba.add(posicion);
        String[] ops = {"Insertar inicio", "Insertar final", "Insertar en posición", "Eliminar", "Buscar", "Invertir"};
        for (int k = 0; k < ops.length; k++) {
            JButton b = new JButton(ops[k]);
            int op = k;
            b.addActionListener(e -> operar(op));
            arriba.add(b);
        }
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(lienzo), BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(1080, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        for (int v : new int[]{12, 7, 33, 18, 4}) lista.insertarFinal(v);
        operar(4);
    }

    void operar(int op) {
        int v, p;
        try { v = Integer.parseInt(valor.getText().trim()); p = Integer.parseInt(posicion.getText().trim()); }
        catch (NumberFormatException e) { info.setText("Escribe números enteros en valor y posición."); return; }
        resaltado = -1;
        switch (op) {
            case 0 -> { lista.insertarInicio(v); info.setText("insertarInicio(" + v + "): O(1), solo cambia la cabeza."); }
            case 1 -> { lista.insertarFinal(v); info.setText("insertarFinal(" + v + "): O(n), hay que recorrer hasta el último nodo."); }
            case 2 -> { lista.insertarEn(p, v); info.setText("insertarEn(" + p + ", " + v + "): se recorre hasta la posición anterior y se enlaza."); }
            case 3 -> info.setText(lista.eliminar(v) ? "eliminar(" + v + "): el anterior ahora apunta al siguiente del eliminado." : v + " no está en la lista.");
            case 4 -> { resaltado = lista.buscar(v); info.setText(resaltado >= 0 ? "buscar(" + v + "): está en la posición " + resaltado + " (se visitaron " + (resaltado + 1) + " nodos)." : v + " no está; se visitaron los " + lista.tamano + " nodos."); }
            default -> { lista.invertir(); info.setText("invertir(): se voltean las referencias con tres punteros (prev, act, sig)."); }
        }
        lienzo.revalidate();
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override public Dimension getPreferredSize() { return new Dimension(80 + lista.tamano * 140 + 120, 250); }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int y = 110, x = 40, i = 0;
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.setColor(new Color(0xC73A1F));
            g.drawString("cabeza", x, y - 50);
            flecha(g, x + 22, y - 44, x + 22, y - 4);
            for (Nodo p = lista.cabeza; p != null; p = p.siguiente, i++) {
                g.setColor(i == resaltado ? new Color(0x0F7570) : new Color(0xF4EFFA));
                g.fillRoundRect(x, y, 90, 50, 12, 12);
                g.setColor(new Color(0x4B1F7E));
                g.drawRoundRect(x, y, 90, 50, 12, 12);
                g.drawLine(x + 58, y, x + 58, y + 50);
                g.setColor(i == resaltado ? Color.WHITE : new Color(0x4B1F7E));
                g.setFont(new Font("SansSerif", Font.BOLD, 18));
                g.drawString(String.valueOf(p.dato), x + 14, y + 32);
                g.setColor(Color.GRAY);
                g.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g.drawString("dato", x + 16, y + 66);
                g.drawString("sig", x + 64, y + 66);
                g.drawString("[" + i + "]", x + 36, y - 8);
                g.setColor(new Color(0x4B1F7E));
                g.fillOval(x + 70, y + 21, 8, 8);
                flecha(g, x + 74, y + 25, x + 138, y + 25);
                x += 140;
            }
            g.setColor(Color.GRAY);
            g.setFont(new Font("Consolas", Font.BOLD, 16));
            g.drawString("null", x + 4, y + 30);
        }

        void flecha(Graphics2D g, int x1, int y1, int x2, int y2) {
            g.setStroke(new BasicStroke(2));
            g.drawLine(x1, y1, x2, y2);
            double a = Math.atan2(y2 - y1, x2 - x1);
            g.fillPolygon(new int[]{x2, (int) (x2 - 10 * Math.cos(a - 0.4)), (int) (x2 - 10 * Math.cos(a + 0.4))},
                          new int[]{y2, (int) (y2 - 10 * Math.sin(a - 0.4)), (int) (y2 - 10 * Math.sin(a + 0.4))}, 3);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ListaEnlazadaVisual().setVisible(true));
    }
}
