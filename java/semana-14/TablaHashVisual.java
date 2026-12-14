import java.awt.*;
import javax.swing.*;

/**
 * Semana 14 · Tablas hash.
 * Diccionario de palabras con una tabla hash con encadenamiento: cada casilla guarda una
 * lista enlazada. Muestra el valor hash de cada clave, las colisiones y el factor de carga;
 * cuando el factor supera 0,75 la tabla se duplica y se reinsertan las claves (rehash).
 * Ejecutar: java TablaHashVisual.java
 */
public class TablaHashVisual extends JFrame {

    static class Entrada {
        final String clave;
        String valor;
        Entrada siguiente;
        Entrada(String c, String v, Entrada s) { clave = c; valor = v; siguiente = s; }
    }

    /** Tabla hash con encadenamiento separado. */
    static class TablaHash {
        Entrada[] casillas = new Entrada[7];
        int tamano, colisiones, rehashes;

        int hash(String c) {
            int h = 0;
            for (int i = 0; i < c.length(); i++) h = 31 * h + c.charAt(i);   // igual que String.hashCode
            return Math.abs(h % casillas.length);
        }

        void poner(String c, String v) {
            int i = hash(c);
            for (Entrada e = casillas[i]; e != null; e = e.siguiente) if (e.clave.equals(c)) { e.valor = v; return; }
            if (casillas[i] != null) colisiones++;
            casillas[i] = new Entrada(c, v, casillas[i]);
            tamano++;
            if (factorCarga() > 0.75) rehash();
        }

        String obtener(String c) {
            for (Entrada e = casillas[hash(c)]; e != null; e = e.siguiente) if (e.clave.equals(c)) return e.valor;
            return null;
        }

        boolean quitar(String c) {
            int i = hash(c);
            Entrada prev = null;
            for (Entrada e = casillas[i]; e != null; prev = e, e = e.siguiente)
                if (e.clave.equals(c)) { if (prev == null) casillas[i] = e.siguiente; else prev.siguiente = e.siguiente; tamano--; return true; }
            return false;
        }

        double factorCarga() { return (double) tamano / casillas.length; }

        void rehash() {
            Entrada[] viejas = casillas;
            casillas = new Entrada[viejas.length * 2 + 1];
            tamano = 0; colisiones = 0; rehashes++;
            for (Entrada e : viejas) for (; e != null; e = e.siguiente) {
                int i = hash(e.clave);
                if (casillas[i] != null) colisiones++;
                casillas[i] = new Entrada(e.clave, e.valor, casillas[i]);
                tamano++;
            }
        }
    }

    final TablaHash tabla = new TablaHash();
    final JTextField clave = new JTextField("pila", 10), valor = new JTextField("estructura LIFO", 16);
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    String resaltada;

    TablaHashVisual() {
        super("Semana 14 · Tabla hash con encadenamiento");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 8));
        JButton poner = new JButton("Poner"), obtener = new JButton("Buscar"), quitar = new JButton("Quitar");
        arriba.add(new JLabel("Clave:")); arriba.add(clave); arriba.add(new JLabel("Valor:")); arriba.add(valor);
        arriba.add(poner); arriba.add(obtener); arriba.add(quitar);
        poner.addActionListener(e -> { tabla.poner(clave.getText().trim(), valor.getText().trim()); resaltada = clave.getText().trim(); actualizar("poner"); });
        obtener.addActionListener(e -> { String v = tabla.obtener(clave.getText().trim()); resaltada = clave.getText().trim(); actualizar(v == null ? "no encontrada" : "valor = \"" + v + "\""); });
        quitar.addActionListener(e -> { resaltada = null; actualizar(tabla.quitar(clave.getText().trim()) ? "quitada" : "no estaba"); });
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(lienzo), BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(1000, 640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        String[][] datos = {{"arreglo", "acceso por índice"}, {"lista", "nodos enlazados"}, {"pila", "LIFO"}, {"cola", "FIFO"},
                            {"arbol", "jerárquico"}, {"grafo", "vértices y aristas"}, {"hash", "acceso O(1) promedio"}, {"heap", "cola de prioridad"},
                            {"avl", "árbol balanceado"}, {"trie", "árbol de prefijos"}};
        for (String[] d : datos) tabla.poner(d[0], d[1]);
        resaltada = "pila";
        actualizar("10 claves insertadas");
    }

    void actualizar(String accion) {
        String c = clave.getText().trim();
        info.setText(String.format("%s · hash(\"%s\") = %d · %d claves en %d casillas · factor de carga %.2f · colisiones %d · rehash %d",
                accion, c, tabla.hash(c), tabla.tamano, tabla.casillas.length, tabla.factorCarga(), tabla.colisiones, tabla.rehashes));
        lienzo.revalidate();
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override public Dimension getPreferredSize() { return new Dimension(940, 20 + tabla.casillas.length * 34); }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int i = 0; i < tabla.casillas.length; i++) {
                int y = 10 + i * 34;
                g.setColor(new Color(0x3A2A50));
                g.fillRect(14, y, 50, 28);
                g.setColor(Color.WHITE);
                g.setFont(new Font("SansSerif", Font.BOLD, 13));
                g.drawString("[" + i + "]", 24, y + 19);
                int x = 80;
                for (Entrada e = tabla.casillas[i]; e != null; e = e.siguiente) {
                    g.setColor(Color.GRAY);
                    g.drawLine(x - 16, y + 14, x, y + 14);
                    boolean r = e.clave.equals(resaltada);
                    g.setColor(r ? new Color(0x0F7570) : new Color(0xF4EFFA));
                    g.fillRoundRect(x, y, 180, 28, 10, 10);
                    g.setColor(new Color(0x4B1F7E));
                    g.drawRoundRect(x, y, 180, 28, 10, 10);
                    g.setColor(r ? Color.WHITE : new Color(0x4B1F7E));
                    g.setFont(new Font("SansSerif", Font.BOLD, 12));
                    g.drawString(e.clave, x + 8, y + 18);
                    g.setFont(new Font("SansSerif", Font.PLAIN, 11));
                    String v = e.valor.length() > 18 ? e.valor.substring(0, 17) + "…" : e.valor;
                    g.drawString(v, x + 66, y + 18);
                    x += 196;
                }
                if (tabla.casillas[i] == null) { g.setColor(Color.LIGHT_GRAY); g.drawString("vacía", 84, y + 19); }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TablaHashVisual().setVisible(true));
    }
}
