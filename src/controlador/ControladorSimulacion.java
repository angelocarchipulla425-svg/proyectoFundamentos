package controlador;

import algoritmos.*;
import modelo.ResultadoSimulacion;
import vista.VentanaPrincipal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ControladorSimulacion {
    private static final int BELADY_MIN = 1;
    private static final int BELADY_MAX = 10;

    private final VentanaPrincipal vista;
    private final ReemplazoAlgoritmo algoritmoFIFO = new FIFOAlgoritmo();
    private final ReemplazoAlgoritmo algoritmoLRU = new LRUAlgoritmo();
    private final ReemplazoAlgoritmo algoritmoOptimo = new OptimoAlgoritmo();
    private final AnalizadorBelady analizadorBelady = new AnalizadorBelady();

    public ControladorSimulacion(VentanaPrincipal vista) {
        this.vista = vista;
    }

    public void ejecutarSimulacion(String algoritmoNombre, String secuenciaTexto, int numMarcos) {
        try {
            List<Integer> secuencia = convertirSecuencia(secuenciaTexto);
            ReemplazoAlgoritmo algoritmo = switch (algoritmoNombre) {
                case "FIFO" -> algoritmoFIFO;
                case "LRU" -> algoritmoLRU;
                case "Óptimo" -> algoritmoOptimo;
                default -> throw new IllegalArgumentException("Algoritmo desconocido: " + algoritmoNombre);
            };
            vista.mostrarResultados(algoritmo.simular(secuencia, numMarcos));
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    public void ejecutarComparativa(String secuenciaTexto, int numMarcos) {
        try {
            List<Integer> secuencia = convertirSecuencia(secuenciaTexto);
            List<ResultadoSimulacion> resultados = new ArrayList<>();
            for (ReemplazoAlgoritmo a : List.of(algoritmoFIFO, algoritmoLRU, algoritmoOptimo)) {
                // Cada algoritmo recibe su propia copia de la secuencia
                resultados.add(a.simular(new ArrayList<>(secuencia), numMarcos));
            }
            vista.mostrarComparativa(resultados);
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    public void ejecutarAnalisisBelady(String secuenciaTexto) {
        try {
            List<Integer> secuencia = convertirSecuencia(secuenciaTexto);
            Map<Integer, Integer> datos =
                    analizadorBelady.analizarAnomalia(secuencia, BELADY_MIN, BELADY_MAX);
            vista.mostrarCurvaBelady(datos);
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /** Convierte "7, 0, 1 2" en la lista [7, 0, 1, 2]. */
    private List<Integer> convertirSecuencia(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Ingrese una secuencia de páginas.");
        }
        List<Integer> secuencia = new ArrayList<>();
        for (String parte : texto.trim().split("[,;\\s]+")) {
            if (parte.isEmpty()) continue;
            if (!parte.matches("\\d{1,6}")) {
                throw new IllegalArgumentException("Valor no válido: \"" + parte + "\". Use enteros no negativos.");
            }
            secuencia.add(Integer.parseInt(parte));
        }
        if (secuencia.isEmpty()) {
            throw new IllegalArgumentException("La secuencia está vacía.");
        }
        return secuencia;
    }
}
