import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Semana 2 · Análisis de algoritmos: contar operaciones.
 * Ejecuta de verdad cuatro algoritmos para distintos tamaños n y cuenta sus operaciones
 * elementales con un contador. La tabla y la gráfica muestran cómo crece cada uno.
 * Ejecutar: java ContadorOperaciones.java
 */
public class ContadorOperaciones extends JFrame {
    static long ops;
    final String[] nombres = {"Sumar un arreglo", "Búsqueda binaria", "Pares (doble for)", "Triángulo (j < i)"};
    final Color[] colores = {new Color(0x0F7570), new Color(0x3B82F6), new Color(0xC73A1F), new Color(0xE0A100)};
    final int[] tamanos = {10, 20, 40, 80, 160, 320};
    final long[][] cuenta = new long[4][tamanos.length];
    final DefaultTableModel modelo = new DefaultTableModel();

    // ----- Algoritmos instrumentados: cada ops++ es una operación elemental -----
    static long sumar(int[] a) { long s = 0; for (int i = 0; i < a.length; i++) { s += a[i]; ops++; } return s; }

    static int binaria(int[] a, int x) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) { ops++; int m = (lo + hi) / 2; if (a[m] == x) return m; if (a[m] < x) lo = m + 1; else hi = m - 1; }
        return -1;
    }

    static int pares(int[] a) { int c = 0; for (int i = 0; i < a.length; i++) for (int j = 0; j < a.length; j++) { ops++; if (a[i] + a[j] == 0) c++; } return c; }

    static int triangulo(int[] a) { int c = 0; for (int i = 0; i < a.length; i++) for (int j = 0; j < i; j++) { ops++; if (a[i] == a[j]) c++; } return c; }

    ContadorOperaciones() {
        super("Semana 2 · Contar operaciones de verdad");
        modelo.addColumn("n");
        for (String n : nombres) modelo.addColumn(n);
        for (int k = 0; k < tamanos.length; k++) {
            int n = tamanos[k];
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = i * 2;
            ops = 0; sumar(a); cuenta[0][k] = ops;
            ops = 0; binaria(a, -1); cuenta[1][k] = ops;
            ops = 0; pares(a); cuenta[2][k] = ops;
            ops = 0; triangulo(a); cuenta[3][k] = ops;
            modelo.addRow(new Object[]{n, cuenta[0][k], cuenta[1][k], cuenta[2][k], cuenta[3][k]});
        }
        JTable t = new JTable(modelo);
        t.setRowHeight(24);
        JScrollPane sp = new JScrollPane(t);
        sp.setPreferredSize(new Dimension(900, 175));
        JTextArea nota = new JTextArea("""
            Fórmulas exactas:  sumar → n    binaria (sin éxito) → ⌊log₂ n⌋ + 1
            pares → n²    triángulo → n(n − 1) / 2
            Fíjate: cuando n se duplica, "sumar" se duplica, "pares" se multiplica por 4 y "binaria" solo suma 1.""");
        nota.setEditable(false);
        nota.setFont(new Font("Consolas", Font.PLAIN, 13));
        nota.setBackground(new Color(0xF4EFFA));
        nota.setMargin(new Insets(8, 12, 8, 12));
        JPanel abajo = new JPanel(new BorderLayout());
        abajo.add(sp, BorderLayout.CENTER);
        abajo.add(nota, BorderLayout.SOUTH);
        add(new Grafica(), BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);
        setSize(940, 680);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    class Grafica extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int x0 = 70, y0 = getHeight() - 40, w = getWidth() - 300, h = getHeight() - 70;
            double maxLog = Math.log10(cuenta[2][tamanos.length - 1]);
            g.setColor(Color.LIGHT_GRAY);
            g.setFont(new Font("SansSerif", Font.PLAIN, 11));
            for (int p = 0; p <= (int) maxLog; p++) {
                int y = y0 - (int) (h * p / maxLog);
                g.drawLine(x0, y, x0 + w, y);
                g.drawString("10^" + p, 30, y + 4);
            }
            for (int k = 0; k < tamanos.length; k++) g.drawString("n=" + tamanos[k], x0 + w * k / (tamanos.length - 1) - 14, y0 + 18);
            g.setStroke(new BasicStroke(3));
            for (int a = 0; a < 4; a++) {
                g.setColor(colores[a]);
                for (int k = 0; k < tamanos.length; k++) {
                    int x = x0 + w * k / (tamanos.length - 1), y = y0 - (int) (h * Math.log10(Math.max(1, cuenta[a][k])) / maxLog);
                    g.fillOval(x - 5, y - 5, 10, 10);
                    if (k > 0) {
                        int xp = x0 + w * (k - 1) / (tamanos.length - 1), yp = y0 - (int) (h * Math.log10(Math.max(1, cuenta[a][k - 1])) / maxLog);
                        g.drawLine(xp, yp, x, y);
                    }
                }
                g.fillRect(x0 + w + 30, 40 + a * 30, 18, 18);
                g.setColor(Color.DARK_GRAY);
                g.setFont(new Font("SansSerif", Font.BOLD, 13));
                g.drawString(nombres[a], x0 + w + 56, 54 + a * 30);
            }
            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g.drawString("Operaciones (escala logarítmica)", x0, 20);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ContadorOperaciones().setVisible(true));
    }
}
