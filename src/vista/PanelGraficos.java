package vista;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class PanelGraficos extends JPanel {
    private final Map<String, Integer> barras = new LinkedHashMap<>();
    private final Map<Integer, Integer> curva = new TreeMap<>();

    private final JPanel panelBarras = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            dibujarBarras(g, getWidth(), getHeight());
        }
    };
    private final JPanel panelLineaBelady = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            dibujarCurva(g, getWidth(), getHeight());
        }
    };

    public PanelGraficos() {
        super(new GridLayout(1, 2, 8, 0));
        panelBarras.setBorder(BorderFactory.createTitledBorder("Fallos por algoritmo"));
        panelLineaBelady.setBorder(BorderFactory.createTitledBorder("Curva de Belady (marcos / fallos)"));
        add(panelBarras);
        add(panelLineaBelady);
        setPreferredSize(new Dimension(900, 230));
    }

    public void actualizarBarras(Map<String, Integer> datos) {
        barras.clear();
        barras.putAll(datos);
        panelBarras.repaint();
    }

    public void actualizarCurva(Map<Integer, Integer> datos) {
        curva.clear();
        curva.putAll(datos);
        panelLineaBelady.repaint();
    }

    private void dibujarBarras(Graphics g, int ancho, int alto) {
        if (barras.isEmpty()) return;
        int max = Math.max(1, barras.values().stream().mapToInt(Integer::intValue).max().orElse(1));
        int espacio = (ancho - 40) / barras.size();
        int i = 0;
        for (Map.Entry<String, Integer> e : barras.entrySet()) {
            int h = e.getValue() * (alto - 70) / max;
            int x = 20 + i++ * espacio + espacio / 4;
            g.setColor(new Color(70, 130, 180));
            g.fillRect(x, alto - 30 - h, espacio / 2, h);
            g.setColor(Color.BLACK);
            g.drawString(e.getKey(), x, alto - 12);
            g.drawString(String.valueOf(e.getValue()), x, alto - 34 - h);
        }
    }

    private void dibujarCurva(Graphics g, int ancho, int alto) {
        if (curva.isEmpty()) return;
        int max = Math.max(1, curva.values().stream().mapToInt(Integer::intValue).max().orElse(1));
        int paso = (ancho - 60) / Math.max(1, curva.size() - 1);
        int i = 0, xAnt = 0, yAnt = 0, fallosAnt = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> e : curva.entrySet()) {
            int x = 30 + i * paso;
            int y = alto - 30 - e.getValue() * (alto - 70) / max;
            boolean anomalia = e.getValue() > fallosAnt;   // más marcos y más fallos
            g.setColor(anomalia ? Color.RED : new Color(70, 130, 180));
            if (i > 0) g.drawLine(xAnt, yAnt, x, y);
            g.fillOval(x - 4, y - 4, 8, 8);
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(e.getValue()), x - 4, y - 8);
            g.drawString(String.valueOf(e.getKey()), x - 4, alto - 12);
            xAnt = x; yAnt = y; fallosAnt = e.getValue(); i++;
        }
    }
}
