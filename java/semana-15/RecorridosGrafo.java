import java.awt.*;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import javax.swing.*;

/**
 * Semana 15 · Grafos: conceptos, representación y recorridos.
 * Un grafo no dirigido representado con listas de adyacencia (y su matriz de adyacencia).
 * Anima el recorrido en anchura (BFS, con cola) y en profundidad (DFS, con pila) desde el
 * vértice que elijas. Haz clic en dos vértices para crear o borrar una arista.
 * Ejecutar: java RecorridosGrafo.java
 */
public class RecorridosGrafo extends JFrame {
    final String[] nombres = {"A", "B", "C", "D", "E", "F", "G", "H", "I"};
    final int[][] pos = {{120, 90}, {300, 60}, {480, 100}, {90, 260}, {280, 230}, {470, 280}, {160, 420}, {350, 400}, {540, 430}};
    final List<List<Integer>> ady = new ArrayList<>();
    final List<Integer> orden = new ArrayList<>();
    final List<int[]> arbol = new ArrayList<>();    // aristas por las que se descubrió cada vértice
    int visibles, seleccionado = -1;
    final JComboBox<String> inicio = new JComboBox<>(nombres);
    final JLabel info = new JLabel(" ");
    final JTextArea matriz = new JTextArea();
    final Lienzo lienzo = new Lienzo();
    Timer reloj;

    RecorridosGrafo() {
        super("Semana 15 · Recorridos BFS y DFS en un grafo");
        for (int i = 0; i < nombres.length; i++) ady.add(new ArrayList<>());
        int[][] aristas = {{0, 1}, {0, 3}, {1, 2}, {1, 4}, {2, 5}, {3, 4}, {3, 6}, {4, 5}, {4, 7}, {5, 8}, {6, 7}, {7, 8}};
        for (int[] a : aristas) conectar(a[0], a[1]);
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton bfs = new JButton("BFS (anchura)"), dfs = new JButton("DFS (profundidad)");
        arriba.add(new JLabel("Inicio:")); arriba.add(inicio); arriba.add(bfs); arriba.add(dfs);
        arriba.add(new JLabel("   Clic en dos vértices para crear o borrar una arista."));
        bfs.addActionListener(e -> recorrer(true));
        dfs.addActionListener(e -> recorrer(false));
        lienzo.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mousePressed(java.awt.event.MouseEvent e) { clic(e.getX(), e.getY()); }
        });
        matriz.setEditable(false);
        matriz.setFont(new Font("Consolas", Font.PLAIN, 13));
        matriz.setBackground(new Color(0x1D1328));
        matriz.setForeground(new Color(0xF2ECFA));
        matriz.setMargin(new Insets(10, 10, 10, 10));
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(matriz, BorderLayout.EAST);
        add(info, BorderLayout.SOUTH);
        setSize(1000, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        mostrarMatriz();
        recorrer(true);
    }

    void conectar(int a, int b) {
        if (ady.get(a).contains(b)) { ady.get(a).remove(Integer.valueOf(b)); ady.get(b).remove(Integer.valueOf(a)); }
        else { ady.get(a).add(b); ady.get(b).add(a); ady.get(a).sort(null); ady.get(b).sort(null); }
    }

    void clic(int x, int y) {
        for (int i = 0; i < pos.length; i++)
            if (Math.hypot(x - pos[i][0], y - pos[i][1]) < 26) {
                if (seleccionado < 0) seleccionado = i;
                else { if (seleccionado != i) conectar(seleccionado, i); seleccionado = -1; mostrarMatriz(); }
                lienzo.repaint();
                return;
            }
        seleccionado = -1;
        lienzo.repaint();
    }

    void mostrarMatriz() {
        StringBuilder s = new StringBuilder("Matriz de adyacencia\n\n   ");
        for (String n : nombres) s.append(n).append(' ');
        s.append('\n');
        for (int i = 0; i < nombres.length; i++) {
            s.append(nombres[i]).append("  ");
            for (int j = 0; j < nombres.length; j++) s.append(ady.get(i).contains(j) ? "1 " : "· ");
            s.append('\n');
        }
        s.append("\nListas de adyacencia\n\n");
        for (int i = 0; i < nombres.length; i++) {
            s.append(nombres[i]).append(" → ");
            for (int j : ady.get(i)) s.append(nombres[j]).append(' ');
            s.append('\n');
        }
        matriz.setText(s.toString());
    }

    void recorrer(boolean anchura) {
        if (reloj != null) reloj.stop();
        orden.clear(); arbol.clear();
        int s = inicio.getSelectedIndex();
        boolean[] visitado = new boolean[nombres.length];
        Deque<int[]> estructura = new ArrayDeque<>();      // {vértice, padre}
        estructura.add(new int[]{s, -1});
        while (!estructura.isEmpty()) {
            int[] par = anchura ? estructura.pollFirst() : estructura.pollLast();   // cola o pila
            int v = par[0];
            if (visitado[v]) continue;
            visitado[v] = true;
            orden.add(v);
            if (par[1] >= 0) arbol.add(new int[]{par[1], v});
            List<Integer> vecinos = new ArrayList<>(ady.get(v));
            if (!anchura) java.util.Collections.reverse(vecinos);    // para que la pila visite en orden alfabético
            for (int w : vecinos) if (!visitado[w]) estructura.addLast(new int[]{w, v});
        }
        visibles = 0;
        String nombre = anchura ? "BFS (cola)" : "DFS (pila)";
        reloj = new Timer(500, e -> {
            visibles++;
            StringBuilder t = new StringBuilder(nombre + " desde " + nombres[s] + ": ");
            for (int i = 0; i < visibles; i++) t.append(nombres[orden.get(i)]).append(' ');
            if (visibles >= orden.size()) { reloj.stop(); if (orden.size() < nombres.length) t.append("  (hay vértices no alcanzables: el grafo no es conexo)"); }
            info.setText(t.toString());
            lienzo.repaint();
        });
        reloj.start();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            List<Integer> vistos = orden.subList(0, Math.min(visibles, orden.size()));
            g.setStroke(new BasicStroke(2));
            g.setColor(Color.LIGHT_GRAY);
            for (int i = 0; i < ady.size(); i++) for (int j : ady.get(i)) if (i < j) g.drawLine(pos[i][0], pos[i][1], pos[j][0], pos[j][1]);
            g.setStroke(new BasicStroke(5));
            g.setColor(new Color(0x0F7570));
            for (int k = 0; k < Math.min(visibles - 1, arbol.size()); k++) {
                int[] a = arbol.get(k);
                g.drawLine(pos[a[0]][0], pos[a[0]][1], pos[a[1]][0], pos[a[1]][1]);
            }
            for (int i = 0; i < nombres.length; i++) {
                int idx = vistos.indexOf(i);
                g.setColor(i == seleccionado ? new Color(0xE0A100) : idx == vistos.size() - 1 && idx >= 0 ? new Color(0xC73A1F) : idx >= 0 ? new Color(0x0F7570) : new Color(0xF4EFFA));
                g.fillOval(pos[i][0] - 24, pos[i][1] - 24, 48, 48);
                g.setColor(new Color(0x4B1F7E));
                g.setStroke(new BasicStroke(2));
                g.drawOval(pos[i][0] - 24, pos[i][1] - 24, 48, 48);
                g.setColor(idx >= 0 ? Color.WHITE : new Color(0x4B1F7E));
                g.setFont(new Font("SansSerif", Font.BOLD, 18));
                g.drawString(nombres[i], pos[i][0] - 6, pos[i][1] + 6);
                if (idx >= 0) { g.setColor(new Color(0xC73A1F)); g.setFont(new Font("SansSerif", Font.BOLD, 12)); g.drawString("#" + (idx + 1), pos[i][0] + 22, pos[i][1] - 20); }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RecorridosGrafo().setVisible(true));
    }
}
