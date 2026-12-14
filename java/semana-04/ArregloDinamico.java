import java.awt.*;
import java.util.Arrays;
import javax.swing.*;

/**
 * Semana 4 · Arreglos estáticos, dinámicos y búsqueda.
 * Un arreglo dinámico hecho a mano (como ArrayList): cuando se llena, crea uno del doble
 * de capacidad y copia los elementos. Se muestra la capacidad, el tamaño y el costo de las copias.
 * Incluye búsqueda binaria animada sobre los elementos (que se mantienen ordenados).
 * Ejecutar: java ArregloDinamico.java
 */
public class ArregloDinamico extends JFrame {

    /** Arreglo dinámico ordenado de enteros. */
    static class ArregloOrdenado {
        int[] datos = new int[2];
        int tamano, copias, redimensiones;

        void insertar(int x) {
            if (tamano == datos.length) {                     // lleno: duplicar
                datos = Arrays.copyOf(datos, datos.length * 2);
                copias += tamano;
                redimensiones++;
            }
            int i = tamano - 1;
            while (i >= 0 && datos[i] > x) { datos[i + 1] = datos[i]; i--; }   // correr a la derecha
            datos[i + 1] = x;
            tamano++;
        }

        boolean eliminar(int x) {
            int p = -1;
            for (int i = 0; i < tamano; i++) if (datos[i] == x) { p = i; break; }
            if (p < 0) return false;
            for (int i = p; i < tamano - 1; i++) datos[i] = datos[i + 1];
            tamano--;
            return true;
        }
    }

    final ArregloOrdenado a = new ArregloOrdenado();
    final JTextField valor = new JTextField("42", 5);
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    int lo = -1, hi = -1, mid = -1, hallado = -1;
    Timer reloj;

    ArregloDinamico() {
        super("Semana 4 · Arreglo dinámico ordenado y búsqueda binaria");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton ins = new JButton("Insertar"), azar = new JButton("Insertar 5 al azar"), del = new JButton("Eliminar"), bus = new JButton("Búsqueda binaria");
        arriba.add(new JLabel("Valor:")); arriba.add(valor); arriba.add(ins); arriba.add(azar); arriba.add(del); arriba.add(bus);
        ins.addActionListener(e -> { Integer v = leer(); if (v != null) { a.insertar(v); limpiar(); } });
        azar.addActionListener(e -> { for (int i = 0; i < 5; i++) a.insertar((int) (Math.random() * 99)); limpiar(); });
        del.addActionListener(e -> { Integer v = leer(); if (v != null) { info.setText(a.eliminar(v) ? "Eliminado " + v : v + " no está"); lienzo.repaint(); } });
        bus.addActionListener(e -> { Integer v = leer(); if (v != null) buscar(v); });
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(1000, 430);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        for (int v : new int[]{15, 3, 42, 27, 8, 61, 33, 50, 19}) a.insertar(v);
        limpiar();
        buscar(42);
    }

    Integer leer() {
        try { return Integer.parseInt(valor.getText().trim()); } catch (NumberFormatException e) { info.setText("Escribe un entero."); return null; }
    }

    void limpiar() {
        lo = hi = mid = hallado = -1;
        info.setText(String.format("Tamaño %d · capacidad %d · redimensiones %d · elementos copiados en total %d (costo amortizado ≈ %.2f por inserción)",
                a.tamano, a.datos.length, a.redimensiones, a.copias, a.tamano == 0 ? 0 : (double) a.copias / a.tamano));
        lienzo.repaint();
    }

    void buscar(int x) {
        if (reloj != null) reloj.stop();
        limpiar();
        lo = 0; hi = a.tamano - 1;
        final int[] pasos = {0};
        reloj = new Timer(700, e -> {
            if (lo > hi) { reloj.stop(); mid = -1; info.setText(x + " no está (" + pasos[0] + " comparaciones)"); lienzo.repaint(); return; }
            mid = (lo + hi) / 2; pasos[0]++;
            if (a.datos[mid] == x) { hallado = mid; reloj.stop(); info.setText("Encontrado " + x + " en la posición " + mid + " con " + pasos[0] + " comparaciones (log₂ n ≈ " + String.format("%.1f", Math.log(a.tamano) / Math.log(2)) + ")"); }
            else if (a.datos[mid] < x) { info.setText("datos[" + mid + "] = " + a.datos[mid] + " < " + x + " → busco a la derecha"); lo = mid + 1; }
            else { info.setText("datos[" + mid + "] = " + a.datos[mid] + " > " + x + " → busco a la izquierda"); hi = mid - 1; }
            lienzo.repaint();
        });
        reloj.start();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int cap = a.datos.length, t = Math.max(18, Math.min(54, (getWidth() - 40) / Math.max(cap, 1))), y = 90;
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.setColor(new Color(0x4B1F7E));
            g.drawString("Memoria reservada: " + cap + " casillas (las grises están vacías)", 20, 40);
            for (int i = 0; i < cap; i++) {
                int x = 20 + i * t;
                boolean usado = i < a.tamano, enRango = i >= lo && i <= hi;
                g.setColor(i == hallado ? new Color(0x0F7570) : i == mid ? new Color(0xC73A1F) : !usado ? new Color(0xE4E4E4) : enRango ? new Color(0xD9C8F0) : lo >= 0 ? new Color(0xF4F4F4) : new Color(0xF4EFFA));
                g.fillRect(x, y, t - 2, t);
                g.setColor(Color.GRAY);
                g.drawRect(x, y, t - 2, t);
                if (usado) {
                    g.setColor(i == hallado || i == mid ? Color.WHITE : Color.DARK_GRAY);
                    g.setFont(new Font("SansSerif", Font.BOLD, t > 30 ? 16 : 11));
                    String s = String.valueOf(a.datos[i]);
                    g.drawString(s, x + t / 2 - g.getFontMetrics().stringWidth(s) / 2 - 1, y + t / 2 + 5);
                }
                g.setColor(Color.GRAY);
                g.setFont(new Font("SansSerif", Font.PLAIN, 10));
                g.drawString(String.valueOf(i), x + 3, y + t + 13);
            }
            if (lo >= 0 && lo <= hi) {
                g.setColor(new Color(0x4B1F7E));
                g.setFont(new Font("SansSerif", Font.BOLD, 12));
                g.drawString("lo", 20 + lo * t + 4, y - 8);
                g.drawString("hi", 20 + hi * t + 4, y - 8);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ArregloDinamico().setVisible(true));
    }
}
