package algoritmos;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import modelo.ResultadoSimulacion;

//evalua fifo en un rango de marcos para detectar si subir marcos sube fallos
public class AnalizadorBelady {
    private final FIFOAlgoritmo algoritmoFIFO;

    public AnalizadorBelady() {
        this.algoritmoFIFO = new FIFOAlgoritmo();
    }

    public Map<Integer, Integer> analizarAnomalia(
            List<Integer> secuencia,
            int rangoMarcosMin,
            int rangoMarcosMax
    ) {
        if (rangoMarcosMin <= 0 || rangoMarcosMax < rangoMarcosMin) {
            throw new IllegalArgumentException("Rango de marcos inválido para el análisis de Belady.");
        }

        Map<Integer, Integer> fallosPorMarco = new LinkedHashMap<>(); // Mantiene orden ascendente de marcos
        for (int m = rangoMarcosMin; m <= rangoMarcosMax; m++) {
            ResultadoSimulacion resultado = algoritmoFIFO.simular(secuencia, m);
            fallosPorMarco.put(m, resultado.getTotalFallos());
        }
        return fallosPorMarco;
    }

    public boolean detectarAnomalia(List<Integer> secuencia) {
        Map<Integer, Integer> serie = analizarAnomalia(secuencia, 1, 6);
        Integer anterior = null;
        for (Integer fallos : serie.values()) {
            if (anterior != null && fallos > anterior) {
                return true; // subieron los fallos -> Belady
            }
            anterior = fallos;
        }
        return false;
    }
}