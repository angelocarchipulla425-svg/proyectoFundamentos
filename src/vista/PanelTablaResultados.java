package vista;

import modelo.PasoSimulacion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PanelTablaResultados extends JPanel {
    private static final int ANCHO = 80, ALTO_MARCO = 45, SEPARACION = 35, MARGEN = 20, ARRIBA = 60;

    private final DefaultTableModel modeloTabla = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int fila, int columna) { return false; }
    };
    private final JTable tablaResultados = new JTable(modeloTabla);

    private final List<PasoSimulacion> fallos = new ArrayList<>();
    private int numMarcos;
    private int aciertos;

    private final JPanel lienzo = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            dibujar((Graphics2D) g);
        }
    };

    // CardLayout permite alternar entre el dibujo y la tabla
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel contenedor = new JPanel(tarjetas);

    public PanelTablaResultados() {
        super(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Resultados"));
        lienzo.setBackground(Color.WHITE);
        contenedor.add(new JScrollPane(lienzo), "dibujo");
        contenedor.add(new JScrollPane(tablaResultados), "tabla");
        add(contenedor, BorderLayout.CENTER);
    }

    /** Se usa en Comparar y Belady. */
    public void mostrar(Object[] columnas, Object[][] filas) {
        modeloTabla.setDataVector(filas, columnas);
        tarjetas.show(contenedor, "tabla");
    }

    /** Se usa en Simular: guarda solo los fallos y cuenta los aciertos. */
    public void mostrarDibujo(List<PasoSimulacion> pasos, int marcos) {
        fallos.clear();
        aciertos = 0;
        numMarcos = marcos;
        for (PasoSimulacion p : pasos) {
            if (p.esAcierto()) aciertos++;
            else fallos.add(p);
        }
        int ancho = MARGEN * 2 + fallos.size() * (ANCHO + SEPARACION);
        int alto = ARRIBA + numMarcos * ALTO_MARCO + 30;
        lienzo.setPreferredSize(new Dimension(ancho, alto));
        lienzo.revalidate();   // actualiza las barras de desplazamiento
        lienzo.repaint();
        tarjetas.show(contenedor, "dibujo");
    }

    private void dibujar(Graphics2D g) {
        if (numMarcos == 0) return;
        g.setFont(g.getFont().deriveFont(Font.BOLD, 15f));
        g.setColor(Color.BLACK);
        g.drawString("Fallos: " + fallos.size() + "     Aciertos: " + aciertos, MARGEN, 22);

        for (int f = 0; f < fallos.size(); f++) {
            PasoSimulacion p = fallos.get(f);
            int x = MARGEN + f * (ANCHO + SEPARACION);

            g.setColor(Color.BLACK);
            g.drawString("Entra " + p.getPaginaReferenciada(), x + 12, ARRIBA - 10);

            for (int i = 0; i < numMarcos; i++) {
                int y = ARRIBA + i * ALTO_MARCO;
                Integer v = i < p.getMarcos().size() ? p.getMarcos().get(i) : null;

                // Resalta el marco donde entró la página nueva
                if (v != null && v == p.getPaginaReferenciada()) {
                    g.setColor(new Color(255, 225, 130));
                    g.fillRect(x, y, ANCHO, ALTO_MARCO);
                }
                g.setColor(new Color(130, 0, 25));
                g.drawRect(x, y, ANCHO, ALTO_MARCO);

                if (v != null && v >= 0) {
                    g.setColor(Color.BLACK);
                    g.drawString(String.valueOf(v), x + ANCHO / 2 - 5, y + ALTO_MARCO / 2 + 6);
                }
            }
        }
    }
}