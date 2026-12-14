import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 5 · Algoritmos de ordenamiento.
 * Visualiza burbuja, selección, inserción, merge sort y quicksort sobre el mismo arreglo.
 * Cada algoritmo registra sus comparaciones e intercambios, que luego se animan.
 * Ejecutar: java VisualizadorOrdenamiento.java
 */
public class VisualizadorOrdenamiento extends JFrame {
    static final int N = 48;
    int[] base = new int[N], vista = new int[N];
    final List<int[]> pasos = new ArrayList<>();   // {tipo, i, j}: 0 comparar, 1 intercambiar, 2 asignar (i = pos, j = valor)
    int paso, comparaciones, escrituras, ci = -1, cj = -1;
    final JComboBox<String> algoritmo = new JComboBox<>(new String[]{"Burbuja", "Selección", "Inserción", "Merge sort", "Quicksort"});
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    final Timer reloj = new Timer(15, e -> avanzar());

    VisualizadorOrdenamiento() {
        super("Semana 5 · Visualizador de algoritmos de ordenamiento");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton ordenar = new JButton("Ordenar"), mezclar = new JButton("Nuevo arreglo");
        JSlider vel = new JSlider(1, 120, 15);
        vel.setInverted(true);
        vel.addChangeListener(e -> reloj.setDelay(vel.getValue()));
        arriba.add(algoritmo); arriba.add(ordenar); arriba.add(mezclar); arriba.add(new JLabel("rápido ↔ lento")); arriba.add(vel);
        ordenar.addActionListener(e -> ordenar());
        mezclar.addActionListener(e -> mezclar());
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(980, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        mezclar();
        algoritmo.setSelectedIndex(4);
        ordenar();
    }

    void mezclar() {
        reloj.stop();
        Random r = new Random();
        for (int i = 0; i < N; i++) base[i] = 5 + r.nextInt(95);
        vista = base.clone();
        ci = cj = -1;
        info.setText("Arreglo de " + N + " elementos. Elige un algoritmo y pulsa Ordenar.");
        lienzo.repaint();
    }

    // ---------- Algoritmos: trabajan sobre una copia y registran los pasos ----------
    int[] a;
    boolean menor(int i, int j) { pasos.add(new int[]{0, i, j}); return a[i] < a[j]; }
    void intercambiar(int i, int j) { pasos.add(new int[]{1, i, j}); int t = a[i]; a[i] = a[j]; a[j] = t; }
    void asignar(int i, int v) { pasos.add(new int[]{2, i, v}); a[i] = v; }

    void burbuja() { for (int i = 0; i < N - 1; i++) for (int j = 0; j < N - 1 - i; j++) if (menor(j + 1, j)) intercambiar(j, j + 1); }

    void seleccion() {
        for (int i = 0; i < N - 1; i++) { int m = i; for (int j = i + 1; j < N; j++) if (menor(j, m)) m = j; if (m != i) intercambiar(i, m); }
    }

    void insercion() { for (int i = 1; i < N; i++) for (int j = i; j > 0 && menor(j, j - 1); j--) intercambiar(j, j - 1); }

    void merge(int lo, int hi) {
        if (hi - lo < 1) return;
        int m = (lo + hi) / 2;
        merge(lo, m); merge(m + 1, hi);
        int[] tmp = new int[hi - lo + 1];
        int i = lo, j = m + 1, k = 0;
        while (i <= m && j <= hi) tmp[k++] = menor(j, i) ? a[j++] : a[i++];
        while (i <= m) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        for (k = 0; k < tmp.length; k++) asignar(lo + k, tmp[k]);
    }

    void quick(int lo, int hi) {
        if (lo >= hi) return;
        int p = lo;                                   // pivote: el último (partición de Lomuto)
        for (int j = lo; j < hi; j++) if (menor(j, hi)) intercambiar(p++, j);
        intercambiar(p, hi);
        quick(lo, p - 1); quick(p + 1, hi);
    }

    void ordenar() {
        reloj.stop();
        a = base.clone(); vista = base.clone();
        pasos.clear();
        switch (algoritmo.getSelectedIndex()) {
            case 0 -> burbuja();
            case 1 -> seleccion();
            case 2 -> insercion();
            case 3 -> merge(0, N - 1);
            default -> quick(0, N - 1);
        }
        paso = comparaciones = escrituras = 0;
        reloj.start();
    }

    void avanzar() {
        for (int k = 0; k < 3 && paso < pasos.size(); k++) {
            int[] p = pasos.get(paso++);
            ci = p[1]; cj = p[0] == 2 ? -1 : p[2];
            if (p[0] == 0) comparaciones++;
            else if (p[0] == 1) { int t = vista[p[1]]; vista[p[1]] = vista[p[2]]; vista[p[2]] = t; escrituras += 2; }
            else { vista[p[1]] = p[2]; escrituras++; }
        }
        if (paso >= pasos.size()) { reloj.stop(); ci = cj = -1; }
        info.setText(algoritmo.getSelectedItem() + " · comparaciones: " + comparaciones + " · escrituras en el arreglo: " + escrituras + (paso >= pasos.size() ? " · ¡ordenado!" : ""));
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            int w = (getWidth() - 20) / N, h = getHeight() - 20;
            for (int i = 0; i < N; i++) {
                g.setColor(i == ci ? new Color(0xC73A1F) : i == cj ? new Color(0xE0A100) : new Color(0x7A4FB0));
                int bh = h * vista[i] / 100;
                g.fillRoundRect(10 + i * w, getHeight() - 10 - bh, w - 3, bh, 6, 6);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VisualizadorOrdenamiento().setVisible(true));
    }
}
