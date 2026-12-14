import java.awt.*;
import javax.swing.*;

/**
 * Semana 1 · Tipos abstractos de datos (TAD).
 * El TAD Fracción: los datos (numerador, denominador) quedan ocultos y solo se usan
 * a través de sus operaciones. El invariante —denominador positivo y fracción simplificada—
 * se garantiza dentro del TAD. Las fracciones se dibujan como tortas.
 * Ejecutar: java TADFraccion.java
 */
public class TADFraccion extends JFrame {

    /** TAD Fracción. Invariante: den > 0 y mcd(num, den) = 1. */
    static final class Fraccion {
        private final int num, den;

        Fraccion(int num, int den) {
            if (den == 0) throw new IllegalArgumentException("El denominador no puede ser 0");
            if (den < 0) { num = -num; den = -den; }
            int m = mcd(Math.abs(num), den);
            this.num = num / m;
            this.den = den / m;
        }

        private static int mcd(int a, int b) { return b == 0 ? Math.max(a, 1) : mcd(b, a % b); }

        Fraccion sumar(Fraccion o) { return new Fraccion(num * o.den + o.num * den, den * o.den); }
        Fraccion restar(Fraccion o) { return new Fraccion(num * o.den - o.num * den, den * o.den); }
        Fraccion multiplicar(Fraccion o) { return new Fraccion(num * o.num, den * o.den); }
        Fraccion dividir(Fraccion o) { return new Fraccion(num * o.den, den * o.num); }
        double valor() { return (double) num / den; }
        int numerador() { return num; }
        int denominador() { return den; }
        @Override public String toString() { return den == 1 ? String.valueOf(num) : num + "/" + den; }
    }

    final JSpinner n1 = sp(3), d1 = sp(4), n2 = sp(2), d2 = sp(6);
    final JComboBox<String> op = new JComboBox<>(new String[]{"+", "−", "×", "÷"});
    final Lienzo lienzo = new Lienzo();
    Fraccion a, b, r;
    String error;

    TADFraccion() {
        super("Semana 1 · El TAD Fracción");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 8));
        arriba.add(new JLabel("a ="));
        arriba.add(n1); arriba.add(new JLabel("/")); arriba.add(d1);
        arriba.add(op);
        arriba.add(new JLabel("b ="));
        arriba.add(n2); arriba.add(new JLabel("/")); arriba.add(d2);
        for (JSpinner s : new JSpinner[]{n1, d1, n2, d2}) s.addChangeListener(e -> calcular());
        op.addActionListener(e -> calcular());
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        setSize(900, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        calcular();
    }

    JSpinner sp(int v) { JSpinner s = new JSpinner(new SpinnerNumberModel(v, -20, 20, 1)); s.setFont(new Font("Consolas", Font.BOLD, 16)); return s; }

    void calcular() {
        try {
            a = new Fraccion((Integer) n1.getValue(), (Integer) d1.getValue());
            b = new Fraccion((Integer) n2.getValue(), (Integer) d2.getValue());
            r = switch (op.getSelectedIndex()) {
                case 0 -> a.sumar(b);
                case 1 -> a.restar(b);
                case 2 -> a.multiplicar(b);
                default -> a.dividir(b);
            };
            error = null;
        } catch (IllegalArgumentException ex) {
            error = ex.getMessage();
        }
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (error != null) {
                g.setColor(new Color(0xC73A1F));
                g.setFont(new Font("SansSerif", Font.BOLD, 20));
                g.drawString("El TAD rechazó la operación: " + error, 40, 80);
                return;
            }
            torta(g, 60, 40, a, "a");
            torta(g, 330, 40, b, "b");
            torta(g, 600, 40, r, "resultado");
            g.setFont(new Font("SansSerif", Font.BOLD, 40));
            g.setColor(new Color(0x4B1F7E));
            g.drawString((String) op.getSelectedItem(), 275, 150);
            g.drawString("=", 545, 150);
            g.setFont(new Font("Consolas", Font.PLAIN, 14));
            g.setColor(Color.DARK_GRAY);
            g.drawString("Interfaz del TAD: sumar, restar, multiplicar, dividir, valor, numerador, denominador", 40, 330);
            g.drawString("Invariante: denominador > 0 y fracción simplificada (se cumple dentro del constructor)", 40, 352);
            g.drawString(String.format("a = %s ≈ %.4f    b = %s ≈ %.4f    resultado = %s ≈ %.4f", a, a.valor(), b, b.valor(), r, r.valor()), 40, 374);
        }

        void torta(Graphics2D g, int x, int y, Fraccion f, String nombre) {
            int d = 180, n = Math.abs(f.numerador()), den = f.denominador();
            int enteros = n / den, resto = n % den;
            g.setColor(new Color(0xF4EFFA));
            g.fillOval(x, y, d, d);
            g.setColor(f.numerador() < 0 ? new Color(0xC73A1F) : new Color(0x7A4FB0));
            if (enteros > 0) g.fillOval(x, y, d, d);
            else g.fillArc(x, y, d, d, 90, -360 * resto / den);
            g.setColor(Color.WHITE);
            if (den <= 24 && enteros == 0)
                for (int i = 0; i < den; i++) {
                    double ang = Math.toRadians(90 - 360.0 * i / den);
                    g.drawLine(x + d / 2, y + d / 2, x + d / 2 + (int) (d / 2 * Math.cos(ang)), y + d / 2 - (int) (d / 2 * Math.sin(ang)));
                }
            g.setColor(new Color(0x4B1F7E));
            g.drawOval(x, y, d, d);
            g.setFont(new Font("SansSerif", Font.BOLD, 22));
            String t = nombre + " = " + f + (enteros > 0 && resto > 0 ? "  (" + enteros + " entero y " + resto + "/" + den + ")" : "");
            g.drawString(nombre + " = " + f, x + 30, y + d + 34);
            if (enteros > 0 && resto > 0) { g.setFont(new Font("SansSerif", Font.PLAIN, 13)); g.drawString(t.substring(t.indexOf('(')), x + 10, y + d + 56); }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TADFraccion().setVisible(true));
    }
}
