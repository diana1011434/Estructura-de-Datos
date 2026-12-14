import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Semana 16 · Problemas clásicos de grafos.
 * Mapa de ciudades de Colombia con distancias aproximadas por carretera (km).
 * Calcula la ruta más corta con el algoritmo de Dijkstra (cola de prioridad) y el árbol
 * de expansión mínima con Prim, para comparar los dos problemas.
 * Ejecutar: java RutaMasCorta.java
 */
public class RutaMasCorta extends JFrame {
    final String[] ciudades = {"Bogotá", "Medellín", "Cali", "Barranquilla", "Cartagena", "Bucaramanga", "Pereira", "Ibagué", "Villavicencio", "Cúcuta", "Neiva"};
    final int[][] pos = {{470, 360}, {300, 270}, {220, 470}, {380, 50}, {280, 80}, {530, 210}, {270, 380}, {360, 420}, {560, 420}, {600, 150}, {380, 530}};
    // distancias aproximadas por carretera, solo para el ejercicio
    final int[][] aristas = {{0, 7, 195}, {0, 8, 86}, {0, 5, 395}, {0, 1, 415}, {0, 10, 305}, {1, 6, 215}, {1, 4, 640}, {1, 5, 390},
                             {2, 6, 215}, {2, 7, 270}, {6, 7, 160}, {7, 10, 210}, {2, 10, 375}, {3, 4, 120}, {3, 5, 560}, {5, 9, 195}, {4, 5, 620}};
    final List<List<int[]>> ady = new ArrayList<>();
    final JComboBox<String> origen = new JComboBox<>(ciudades), destino = new JComboBox<>(ciudades);
    final DefaultTableModel tabla = new DefaultTableModel(new String[]{"Ciudad", "Distancia (km)", "Llega desde"}, 0);
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    List<Integer> ruta = new ArrayList<>();
    final List<int[]> mst = new ArrayList<>();
    boolean verMst;

    RutaMasCorta() {
        super("Semana 16 · Ruta más corta (Dijkstra) y árbol mínimo (Prim)");
        for (int i = 0; i < ciudades.length; i++) ady.add(new ArrayList<>());
        for (int[] a : aristas) { ady.get(a[0]).add(new int[]{a[1], a[2]}); ady.get(a[1]).add(new int[]{a[0], a[2]}); }
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton calc = new JButton("Ruta más corta"), prim = new JButton("Árbol de expansión mínima");
        arriba.add(new JLabel("Desde:")); arriba.add(origen); arriba.add(new JLabel("Hasta:")); arriba.add(destino); arriba.add(calc); arriba.add(prim);
        calc.addActionListener(e -> dijkstra());
        prim.addActionListener(e -> prim());
        JTable t = new JTable(tabla);
        t.setRowHeight(22);
        JScrollPane sp = new JScrollPane(t);
        sp.setPreferredSize(new Dimension(330, 400));
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(sp, BorderLayout.EAST);
        add(info, BorderLayout.SOUTH);
        setSize(1100, 680);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        origen.setSelectedIndex(2);
        destino.setSelectedIndex(9);
        dijkstra();
    }

    void dijkstra() {
        verMst = false;
        int s = origen.getSelectedIndex(), d = destino.getSelectedIndex(), n = ciudades.length;
        int[] dist = new int[n], prev = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[s] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);   // {vértice, distancia}
        pq.add(new int[]{s, 0});
        while (!pq.isEmpty()) {
            int[] u = pq.poll();
            if (u[1] > dist[u[0]]) continue;                       // entrada vieja
            for (int[] e : ady.get(u[0])) {
                int nd = dist[u[0]] + e[1];
                if (nd < dist[e[0]]) { dist[e[0]] = nd; prev[e[0]] = u[0]; pq.add(new int[]{e[0], nd}); }   // relajación
            }
        }
        tabla.setRowCount(0);
        for (int i = 0; i < n; i++) tabla.addRow(new Object[]{ciudades[i], dist[i] == Integer.MAX_VALUE ? "∞" : dist[i], prev[i] < 0 ? "—" : ciudades[prev[i]]});
        ruta = new ArrayList<>();
        for (int v = d; v != -1; v = prev[v]) ruta.add(0, v);
        StringBuilder r = new StringBuilder();
        for (int v : ruta) r.append(r.length() > 0 ? " → " : "").append(ciudades[v]);
        info.setText("Ruta más corta: " + r + " = " + dist[d] + " km");
        lienzo.repaint();
    }

    void prim() {
        verMst = true;
        mst.clear();
        int n = ciudades.length, total = 0;
        boolean[] en = new boolean[n];
        en[0] = true;
        for (int k = 1; k < n; k++) {
            int[] mejor = null;
            for (int[] a : aristas)
                if (en[a[0]] != en[a[1]] && (mejor == null || a[2] < mejor[2])) mejor = a;      // arista más barata que cruza el corte
            if (mejor == null) break;
            mst.add(mejor);
            en[mejor[0]] = en[mejor[1]] = true;
            total += mejor[2];
        }
        info.setText("Árbol de expansión mínima (Prim): " + mst.size() + " tramos que conectan todas las ciudades con " + total + " km en total");
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        boolean enRuta(int a, int b) {
            for (int i = 0; i + 1 < ruta.size(); i++) if ((ruta.get(i) == a && ruta.get(i + 1) == b) || (ruta.get(i) == b && ruta.get(i + 1) == a)) return true;
            return false;
        }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            setBackground(new Color(0xF7F4EC));
            for (int[] a : aristas) {
                boolean marca = verMst ? mst.contains(a) : enRuta(a[0], a[1]);
                g.setColor(marca ? (verMst ? new Color(0xE0A100) : new Color(0xC73A1F)) : new Color(0xC9C0D6));
                g.setStroke(new BasicStroke(marca ? 6 : 2));
                g.drawLine(pos[a[0]][0], pos[a[0]][1], pos[a[1]][0], pos[a[1]][1]);
                g.setColor(Color.DARK_GRAY);
                g.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g.drawString(String.valueOf(a[2]), (pos[a[0]][0] + pos[a[1]][0]) / 2 + 4, (pos[a[0]][1] + pos[a[1]][1]) / 2 - 4);
            }
            for (int i = 0; i < ciudades.length; i++) {
                boolean r = !verMst && ruta.contains(i);
                g.setColor(r ? new Color(0xC73A1F) : new Color(0x4B1F7E));
                g.fillOval(pos[i][0] - 10, pos[i][1] - 10, 20, 20);
                g.setColor(Color.BLACK);
                g.setFont(new Font("SansSerif", Font.BOLD, 13));
                g.drawString(ciudades[i], pos[i][0] + 12, pos[i][1] + 5);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RutaMasCorta().setVisible(true));
    }
}
