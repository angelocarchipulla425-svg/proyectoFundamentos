package pruebas;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import algoritmos.AnalizadorBelady;
import algoritmos.FIFOAlgoritmo;
import algoritmos.LRUAlgoritmo;
import algoritmos.OptimoAlgoritmo;
import algoritmos.ReemplazoAlgoritmo;
import modelo.PasoSimulacion;
import modelo.ResultadoSimulacion;

public class MainPrueba {

    public static void main(String[] args) {
        // Caso clásico que SÍ presenta anomalía de Belady en FIFO
        List<Integer> secuenciaBelady = Arrays.asList(1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5);
        int marcos = 3;

        ReemplazoAlgoritmo fifo = new FIFOAlgoritmo();
        ReemplazoAlgoritmo lru = new LRUAlgoritmo();
        ReemplazoAlgoritmo optimo = new OptimoAlgoritmo();

        System.out.println("=== COMPARATIVA (Secuencia: " + secuenciaBelady + ", Marcos: " + marcos + ") ===");
        ResultadoSimulacion rFifo = fifo.simular(secuenciaBelady, marcos);
        ResultadoSimulacion rLru = lru.simular(secuenciaBelady, marcos);
        ResultadoSimulacion rOptimo = optimo.simular(secuenciaBelady, marcos);

        System.out.println(rFifo.getResumen());
        System.out.println(rLru.getResumen());
        System.out.println(rOptimo.getResumen());

        System.out.println("\n=== DETALLE PASO A PASO: FIFO (3 marcos) ===");
        imprimirPasos(rFifo);

        System.out.println("\n=== ANÁLISIS DE ANOMALÍA DE BELADY (FIFO) ===");
        AnalizadorBelady analizador = new AnalizadorBelady();
        Map<Integer, Integer> curva = analizador.analizarAnomalia(secuenciaBelady, 1, 6);
        for (Map.Entry<Integer, Integer> entry : curva.entrySet()) {
            System.out.printf("Marcos: %d -> Fallos: %d%n", entry.getKey(), entry.getValue());
        }
        System.out.println("¿Se detectó anomalía de Belady?: " + (analizador.detectarAnomalia(secuenciaBelady) ? "SI" : "NO"));
    }

    private static void imprimirPasos(ResultadoSimulacion resultado) {
        int numPaso = 1;
        for (PasoSimulacion paso : resultado.getPasos()) {
            String estado = paso.esAcierto() ? "ACIERTO" : "FALLO  ";
            String reemplazo = (paso.getPaginaReemplazada() == null)
                    ? "-"
                    : "Sale pág. " + paso.getPaginaReemplazada() + " (índice " + paso.getIndiceReemplazo() + ")";
            System.out.printf(
                    "Paso %2d | Ref: %d | %s | Marcos: %-12s | %s%n",
                    numPaso++,
                    paso.getPaginaReferenciada(),
                    estado,
                    paso.getMarcos(),
                    reemplazo
            );
        }
    }
}