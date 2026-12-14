import java.awt.*;
import java.util.function.DoubleUnaryOperator;
import javax.swing.*;

/**
 * Semana 3 · Notación asintótica y complejidad espacial.
 * Grafica las funciones de crecimiento más comunes y calcula cuánto tardaría un computador
 * que hace mil millones de operaciones por segundo para cada una, con el n que elijas.
 * Ejecutar: java CrecimientoAsintotico.java
 */
public class CrecimientoAsintotico extends JFrame {
    final String[] nombres = {"O(1)", "O(log n)", "O(n)", "O(n log n)", "O(n²)", "O(n³)", "O(2ⁿ)"};
    final DoubleUnaryOperator[] f = {n -> 1, n -> Math.log(n) / Math.log(2), n -> n, n -> n * Math.log(n) / Math.log(2), n -> n * n, n -> n * n * n, n -> Math.pow(2, n)};
    final Color[] col = {new Color(0x5E5470), new Color(0x3B82F6), new Color(0x0F7570), new Color(0x7A4FB0), new Color(0xE0A100), new Color(0xE07A1F), new Color(0xC73A1F)};
    final JSlider rango = new JSlider(5, 60, 20);
    final JTextField nGrande = new JTextField("1000000", 10);
    final JTextArea tiempos = new JTextArea();
    final Grafica grafica = new Grafica();

    CrecimientoAsintotico() {
        super("Semana 3 · ¿Qué tan rápido crece?");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        arriba.add(new JLabel("Eje x hasta n ="));
        rango.setMajorTickSpacing(10); rango.setPaintLabels(true);
        arriba.add(rango);
        arriba.add(new JLabel("   Tiempo para n ="));
        arriba.add(nGrande);
        JButton calc = new JButton("Calcular tiempos");
        arriba.add(calc);
        rango.addChangeListener(e -> grafica.repaint());
        calc.addActionListener(e -> tiempos());
        nGrande.addActionListener(e -> tiempos());
        tiempos.setEditable(false);
        tiempos.setFont(new Font("Consolas", Font.PLAIN, 14));
        tiempos.setBackground(new Color(0x1D1328));
        tiempos.setForeground(new Color(0xF2ECFA));
        tiempos.setMargin(new Insets(12, 12, 12, 12));
        tiempos.setPreferredSize(new Dimension(330, 400));
        add(arriba, BorderLayout.NORTH);
        add(grafica, BorderLayout.CENTER);
        add(tiempos, BorderLayout.EAST);
        setSize(1000, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        tiempos();
    }

    static String legible(double seg) {
        if (Double.isInfinite(seg) || seg > 3.15e7 * 1e12) return "más que la edad del universo";
        if (seg < 1e-6) return String.format("%.0f ns", seg * 1e9);
        if (seg < 1e-3) return String.format("%.1f µs", seg * 1e6);
        if (seg < 1) return String.format("%.1f ms", seg * 1e3);
        if (seg < 60) return String.format("%.1f s", seg);
        if (seg < 3600) return String.format("%.1f min", seg / 60);
        if (seg < 86400) return String.format("%.1f horas", seg / 3600);
        if (seg < 3.15e7) return String.format("%.1f días", seg / 86400);
        return String.format("%.3g años", seg / 3.15e7);
    }

    void tiempos() {
        double n;
        try { n = Double.parseDouble(nGrande.getText().trim()); } catch (NumberFormatException e) { tiempos.setText("Escribe un número."); return; }
        StringBuilder s = new StringBuilder("A 10⁹ operaciones por segundo\ncon n = " + String.format("%,.0f", n) + ":\n\n");
        for (int i = 0; i < f.length; i++) s.append(String.format("%-11s %s%n", nombres[i], legible(f[i].applyAsDouble(n) / 1e9)));
        s.append("\nEspacio: un arreglo de n int\nocupa ").append(String.format("%,.0f", n * 4)).append(" bytes → O(n).\nUna matriz n×n ocupa O(n²).");
        tiempos.setText(s.toString());
    }

    class Grafica extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int x0 = 50, y0 = getHeight() - 40, w = getWidth() - 80, h = getHeight() - 70, nmax = rango.getValue();
            double ymax = nmax * nmax * 1.2;      // se recorta arriba para ver la diferencia
            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(x0, y0, x0 + w, y0); g.drawLine(x0, y0, x0, y0 - h);
            g.drawString("n", x0 + w - 6, y0 + 16);
            g.drawString(String.valueOf(nmax), x0 + w - 20, y0 + 30);
            g.setStroke(new BasicStroke(3));
            for (int k = 0; k < f.length; k++) {
                g.setColor(col[k]);
                int px = -1, py = -1;
                for (int x = 1; x <= w; x++) {
                    double n = 1 + (nmax - 1.0) * x / w, v = f[k].applyAsDouble(n);
                    int y = y0 - (int) (h * Math.min(v, ymax) / ymax);
                    if (px >= 0) g.drawLine(x0 + px, py, x0 + x, y);
                    px = x; py = y;
                }
                g.fillRect(x0 + 20, 20 + k * 24, 16, 16);
                g.setFont(new Font("SansSerif", Font.BOLD, 14));
                g.drawString(nombres[k], x0 + 44, 34 + k * 24);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CrecimientoAsintotico().setVisible(true));
    }
}
