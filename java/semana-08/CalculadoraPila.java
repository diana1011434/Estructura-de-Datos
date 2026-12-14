import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Semana 8 · Pilas.
 * Calculadora que usa una pila hecha a mano para: 1) revisar que los paréntesis estén balanceados,
 * 2) convertir la expresión de infija a postfija (algoritmo de Dijkstra, "shunting yard") y
 * 3) evaluar la postfija. Cada push y pop queda registrado en la tabla y la pila se dibuja.
 * Ejecutar: java CalculadoraPila.java
 */
public class CalculadoraPila extends JFrame {

    /** Pila genérica con arreglo que crece. */
    static class Pila<T> {
        private Object[] datos = new Object[4];
        private int tope;
        void push(T x) { if (tope == datos.length) datos = java.util.Arrays.copyOf(datos, tope * 2); datos[tope++] = x; }
        @SuppressWarnings("unchecked") T pop() { if (tope == 0) throw new IllegalStateException("Pila vacía"); T x = (T) datos[--tope]; datos[tope] = null; return x; }
        @SuppressWarnings("unchecked") T peek() { return tope == 0 ? null : (T) datos[tope - 1]; }
        boolean vacia() { return tope == 0; }
        List<String> contenido() { List<String> l = new ArrayList<>(); for (int i = 0; i < tope; i++) l.add(String.valueOf(datos[i])); return l; }
    }

    final JTextField expr = new JTextField("(3 + 4) * 2 - 10 / (1 + 4)", 28);
    final DefaultTableModel pasos = new DefaultTableModel(new String[]{"Paso", "Token", "Acción", "Pila", "Salida"}, 0);
    final JLabel resultado = new JLabel(" ");
    List<String> ultimaPila = new ArrayList<>();
    final Dibujo dibujo = new Dibujo();

    CalculadoraPila() {
        super("Semana 8 · Calculadora con pilas");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        expr.setFont(new Font("Consolas", Font.PLAIN, 16));
        JButton calc = new JButton("Calcular");
        arriba.add(new JLabel("Expresión:")); arriba.add(expr); arriba.add(calc);
        calc.addActionListener(e -> calcular());
        expr.addActionListener(e -> calcular());
        JTable t = new JTable(pasos);
        t.setRowHeight(22);
        t.setFont(new Font("Consolas", Font.PLAIN, 13));
        t.getColumnModel().getColumn(0).setMaxWidth(50);
        t.getColumnModel().getColumn(1).setMaxWidth(60);
        resultado.setFont(new Font("SansSerif", Font.BOLD, 16));
        resultado.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(t), BorderLayout.CENTER);
        add(dibujo, BorderLayout.EAST);
        add(resultado, BorderLayout.SOUTH);
        setSize(1060, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        calcular();
    }

    static List<String> tokens(String s) {
        List<String> t = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                int j = i;
                while (j < s.length() && (Character.isDigit(s.charAt(j)) || s.charAt(j) == '.')) j++;
                t.add(s.substring(i, j)); i = j - 1;
            } else if ("+-*/()".indexOf(c) >= 0) t.add(String.valueOf(c));
            else if (!Character.isWhitespace(c)) throw new IllegalArgumentException("Carácter no válido: " + c);
        }
        return t;
    }

    static int prioridad(String op) { return op.equals("+") || op.equals("-") ? 1 : 2; }

    void registrar(String tok, String accion, Pila<?> p, List<String> salida) {
        ultimaPila = p.contenido();
        pasos.addRow(new Object[]{pasos.getRowCount() + 1, tok, accion, String.join(" ", ultimaPila), String.join(" ", salida)});
    }

    void calcular() {
        pasos.setRowCount(0);
        try {
            List<String> tk = tokens(expr.getText());
            // 1. Balanceo y conversión a postfija con una pila de operadores
            Pila<String> ops = new Pila<>();
            List<String> salida = new ArrayList<>();
            for (String t : tk) {
                if (Character.isDigit(t.charAt(0))) { salida.add(t); registrar(t, "número → salida", ops, salida); }
                else if (t.equals("(")) { ops.push(t); registrar(t, "push (", ops, salida); }
                else if (t.equals(")")) {
                    while (!ops.vacia() && !ops.peek().equals("(")) { salida.add(ops.pop()); registrar(t, "pop operador → salida", ops, salida); }
                    if (ops.vacia()) throw new IllegalArgumentException("Hay un ')' sin su '('");
                    ops.pop(); registrar(t, "pop ( (se descarta)", ops, salida);
                } else {
                    while (!ops.vacia() && !ops.peek().equals("(") && prioridad(ops.peek()) >= prioridad(t)) { salida.add(ops.pop()); registrar(t, "pop " + salida.get(salida.size() - 1) + " (mayor o igual prioridad)", ops, salida); }
                    ops.push(t); registrar(t, "push " + t, ops, salida);
                }
            }
            while (!ops.vacia()) {
                String o = ops.pop();
                if (o.equals("(")) throw new IllegalArgumentException("Hay un '(' sin cerrar");
                salida.add(o); registrar("fin", "pop " + o + " → salida", ops, salida);
            }
            // 2. Evaluación de la postfija con una pila de números
            Pila<Double> nums = new Pila<>();
            for (String t : salida) {
                if (Character.isDigit(t.charAt(0))) nums.push(Double.parseDouble(t));
                else {
                    double b = nums.pop(), a = nums.pop();
                    nums.push(switch (t) { case "+" -> a + b; case "-" -> a - b; case "*" -> a * b; default -> a / b; });
                }
                registrar(t, "evaluar", nums, List.of());
            }
            double r = nums.pop();
            if (!nums.vacia()) throw new IllegalArgumentException("Sobran números");
            resultado.setForeground(new Color(0x0F7570));
            resultado.setText("Postfija: " + String.join(" ", salida) + "    Resultado = " + (r == Math.rint(r) ? String.valueOf((long) r) : String.format("%.4f", r)));
        } catch (RuntimeException ex) {
            resultado.setForeground(new Color(0xC73A1F));
            resultado.setText("Error: " + ex.getMessage());
        }
        dibujo.repaint();
    }

    class Dibujo extends JPanel {
        Dibujo() { setPreferredSize(new Dimension(170, 400)); }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int x = 30, base = getHeight() - 30;
            g.setColor(new Color(0x4B1F7E));
            g.setStroke(new BasicStroke(3));
            g.drawLine(x - 6, 60, x - 6, base); g.drawLine(x - 6, base, x + 116, base); g.drawLine(x + 116, base, x + 116, 60);
            g.setFont(new Font("SansSerif", Font.BOLD, 13));
            g.drawString("Pila (estado final)", 22, 40);
            for (int i = 0; i < ultimaPila.size(); i++) {
                int y = base - (i + 1) * 36;
                g.setColor(i == ultimaPila.size() - 1 ? new Color(0xC73A1F) : new Color(0x7A4FB0));
                g.fillRoundRect(x, y + 2, 104, 32, 10, 10);
                g.setColor(Color.WHITE);
                g.drawString(ultimaPila.get(i), x + 40, y + 23);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraPila().setVisible(true));
    }
}
