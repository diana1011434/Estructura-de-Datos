import java.awt.*;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 9 · Colas, colas circulares y colas de prioridad.
 * Simulador de la fila de un banco. Los clientes llegan al azar y esperan en una cola circular
 * (arreglo con frente y final que dan la vuelta); los clientes preferenciales van en una cola
 * de prioridad y se atienden primero. Se mide la espera promedio.
 * Ejecutar: java SimuladorBanco.java
 */
public class SimuladorBanco extends JFrame {

    record Cliente(int turno, boolean preferencial, int llegada, int tramite) {}

    /** Cola circular de capacidad fija. */
    static class ColaCircular {
        final Cliente[] datos;
        int frente, fin, tamano;
        ColaCircular(int cap) { datos = new Cliente[cap]; }
        boolean llena() { return tamano == datos.length; }
        boolean vacia() { return tamano == 0; }
        void encolar(Cliente c) { datos[fin] = c; fin = (fin + 1) % datos.length; tamano++; }
        Cliente desencolar() { Cliente c = datos[frente]; datos[frente] = null; frente = (frente + 1) % datos.length; tamano--; return c; }
    }

    final ColaCircular general = new ColaCircular(12), preferencial = new ColaCircular(6);
    final Cliente[] cajas = new Cliente[3];
    final int[] restante = new int[3];
    int tiempo, turnos, atendidos, rechazados, esperaTotal;
    final JSlider llegada = new JSlider(5, 95, 75);
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    final Random azar = new Random(3);
    final Timer reloj = new Timer(250, e -> tic());

    SimuladorBanco() {
        super("Semana 9 · Simulador de filas con colas");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton play = new JButton("▶ / ❚❚"), reset = new JButton("Reiniciar");
        arriba.add(play); arriba.add(reset); arriba.add(new JLabel("Probabilidad de llegada (%):")); arriba.add(llegada);
        llegada.setMajorTickSpacing(25); llegada.setPaintLabels(true);
        play.addActionListener(e -> { if (reloj.isRunning()) reloj.stop(); else reloj.start(); });
        reset.addActionListener(e -> reiniciar());
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(1000, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        for (int i = 0; i < 40; i++) tic();
        reloj.start();
    }

    void reiniciar() {
        while (!general.vacia()) general.desencolar();
        while (!preferencial.vacia()) preferencial.desencolar();
        java.util.Arrays.fill(cajas, null);
        tiempo = turnos = atendidos = rechazados = esperaTotal = 0;
        lienzo.repaint();
    }

    void tic() {
        tiempo++;
        if (azar.nextInt(100) < llegada.getValue()) {               // llega un cliente
            boolean pref = azar.nextInt(100) < 20;
            Cliente c = new Cliente(++turnos, pref, tiempo, 3 + azar.nextInt(8));
            ColaCircular cola = pref ? preferencial : general;
            if (cola.llena()) rechazados++; else cola.encolar(c);
        }
        for (int k = 0; k < cajas.length; k++) {
            if (cajas[k] != null && --restante[k] <= 0) { cajas[k] = null; atendidos++; }
            if (cajas[k] == null) {
                // prioridad: primero la cola preferencial
                Cliente c = !preferencial.vacia() ? preferencial.desencolar() : !general.vacia() ? general.desencolar() : null;
                if (c != null) { cajas[k] = c; restante[k] = c.tramite(); esperaTotal += tiempo - c.llegada(); }
            }
        }
        info.setText(String.format("Tiempo %d · atendidos %d · en espera %d · rechazados (cola llena) %d · espera promedio %.1f minutos",
                tiempo, atendidos, general.tamano + preferencial.tamano, rechazados, atendidos == 0 ? 0.0 : (double) esperaTotal / Math.max(1, atendidos)));
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            cola(g, general, 30, 40, "Cola general (circular, capacidad " + general.datos.length + ")");
            cola(g, preferencial, 30, 200, "Cola preferencial (se atiende primero)");
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            for (int k = 0; k < cajas.length; k++) {
                int x = 780, y = 40 + k * 110;
                g.setColor(new Color(0x3A2A50));
                g.fillRoundRect(x, y, 170, 90, 14, 14);
                g.setColor(Color.WHITE);
                g.setFont(new Font("SansSerif", Font.BOLD, 14));
                g.drawString("Caja " + (k + 1), x + 12, y + 22);
                if (cajas[k] != null) {
                    cliente(g, cajas[k], x + 60, y + 34);
                    g.setColor(Color.WHITE);
                    g.drawString(restante[k] + " min", x + 110, y + 62);
                } else g.drawString("libre", x + 70, y + 60);
            }
        }

        void cola(Graphics2D g, ColaCircular c, int x, int y, String titulo) {
            g.setColor(new Color(0x4B1F7E));
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.drawString(titulo, x, y);
            for (int i = 0; i < c.datos.length; i++) {
                int cx = x + i * 58, cy = y + 14;
                g.setColor(new Color(0xF4EFFA));
                g.fillRoundRect(cx, cy, 54, 70, 10, 10);
                g.setColor(Color.LIGHT_GRAY);
                g.drawRoundRect(cx, cy, 54, 70, 10, 10);
                if (c.datos[i] != null) cliente(g, c.datos[i], cx + 8, cy + 8);
                g.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g.setColor(Color.GRAY);
                g.drawString("[" + i + "]", cx + 18, cy + 88);
                g.setColor(new Color(0xC73A1F));
                g.setFont(new Font("SansSerif", Font.BOLD, 11));
                if (i == c.frente) g.drawString("frente", cx + 8, cy + 104);
                if (i == c.fin) g.drawString("fin", cx + 18, cy + 118);
            }
        }

        void cliente(Graphics2D g, Cliente c, int x, int y) {
            g.setColor(c.preferencial() ? new Color(0xE0A100) : new Color(0x0F7570));
            g.fillOval(x + 10, y, 18, 18);
            g.fillRoundRect(x + 3, y + 20, 32, 26, 10, 10);
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, 11));
            g.drawString(String.valueOf(c.turno()), x + 9, y + 38);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimuladorBanco().setVisible(true));
    }
}
