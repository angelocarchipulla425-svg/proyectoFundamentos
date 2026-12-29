package vista;

import controlador.ControladorSimulacion;
import modelo.PasoSimulacion;
import modelo.ResultadoSimulacion;
import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class VentanaPrincipal extends JFrame {
    private final ControladorSimulacion controlador;
    private final PanelEntrada panelEntrada = new PanelEntrada();
    private final PanelTablaResultados panelTabla = new PanelTablaResultados();
    private final PanelGraficos panelGraficos = new PanelGraficos();
    private final PanelExplicacion panelExplicacion = new PanelExplicacion();

    public VentanaPrincipal() {
        super("Simulador de Reemplazo de Páginas");
        controlador = new ControladorSimulacion(this);
        inicializarComponentes();
    }

    public void inicializarComponentes() {
        setLayout(new BorderLayout(8, 8));
        add(panelEntrada, BorderLayout.NORTH);
        add(panelTabla, BorderLayout.CENTER);
        add(panelExplicacion, BorderLayout.EAST);
        add(panelGraficos, BorderLayout.SOUTH);

        panelEntrada.getBtnSimular().addActionListener(e -> controlador.ejecutarSimulacion(
                panelEntrada.getAlgoritmo(), panelEntrada.getSecuencia(), panelEntrada.getNumMarcos()));
        panelEntrada.getBtnComparar().addActionListener(e -> controlador.ejecutarComparativa(
                panelEntrada.getSecuencia(), panelEntrada.getNumMarcos()));
        panelEntrada.getBtnBelady().addActionListener(e ->
                controlador.ejecutarAnalisisBelady(panelEntrada.getSecuencia()));

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);
    }

    public void mostrarResultados(ResultadoSimulacion resultado) {
        List<PasoSimulacion> pasos = resultado.getPasos();
        StringBuilder texto = new StringBuilder(resultado.getResumen()).append("\n\n");

        for (int f = 0; f < pasos.size(); f++) {
            PasoSimulacion p = pasos.get(f);
            Integer salida = p.getPaginaReemplazada();
            texto.append("Paso ").append(f + 1).append(": página ").append(p.getPaginaReferenciada());
            if (p.esAcierto()) texto.append(" ya estaba en memoria (acierto).\n");
            else if (salida != null && salida >= 0)
                texto.append(" no estaba; reemplaza a la ").append(salida).append(".\n");
            else texto.append(" no estaba; ocupa un marco libre.\n");
        }
        panelGraficos.setVisible(false);   // deja más espacio al dibujo
        panelTabla.mostrarDibujo(pasos, resultado.getMarcosIniciales());
        panelExplicacion.mostrar(texto.toString());
    }

    public void mostrarComparativa(List<ResultadoSimulacion> resultados) {
        panelGraficos.setVisible(true);
        String[] columnas = {"Algoritmo", "Fallos", "Aciertos", "Tasa de fallos"};
        Object[][] filas = new Object[resultados.size()][];
        Map<String, Integer> barras = new LinkedHashMap<>();
        StringBuilder texto = new StringBuilder("Comparativa (menos fallos es mejor)\n\n");

        for (int i = 0; i < resultados.size(); i++) {
            ResultadoSimulacion r = resultados.get(i);
            int total = r.getTotalFallos() + r.getTotalAciertos();
            double porcentaje = total == 0 ? 0 : 100.0 * r.getTotalFallos() / total;
            filas[i] = new Object[]{r.getAlgoritmo(), r.getTotalFallos(), r.getTotalAciertos(),
                    String.format("%.1f %%", porcentaje)};
            barras.put(r.getAlgoritmo(), r.getTotalFallos());
            texto.append(r.getResumen()).append("\n\n");
        }
        panelTabla.mostrar(columnas, filas);
        panelGraficos.actualizarBarras(barras);
        panelExplicacion.mostrar(texto.toString());
    }

    public void mostrarCurvaBelady(Map<Integer, Integer> datosBelady) {
        panelGraficos.setVisible(true);
        Object[][] filas = new Object[datosBelady.size()][];
        StringBuilder texto = new StringBuilder("Análisis de Belady (FIFO)\n\n");
        Integer anterior = null;
        boolean hayAnomalia = false;
        int i = 0;
        for (Map.Entry<Integer, Integer> e : new TreeMap<>(datosBelady).entrySet()) {
            filas[i++] = new Object[]{e.getKey(), e.getValue()};
            if (anterior != null && e.getValue() > anterior) {
                hayAnomalia = true;
                texto.append("Con ").append(e.getKey()).append(" marcos hay ")
                     .append(e.getValue()).append(" fallos, más que los ").append(anterior)
                     .append(" del caso anterior.\n");
            }
            anterior = e.getValue();
        }
        texto.append(hayAnomalia ? "\nSe presenta la anomalía de Belady."
                                 : "No se presenta la anomalía con esta secuencia.");
        panelTabla.mostrar(new String[]{"Marcos", "Fallos"}, filas);
        panelGraficos.actualizarCurva(datosBelady);
        panelExplicacion.mostrar(texto.toString());
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}