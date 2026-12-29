package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Resume toda la simulación y calcula metricas al construirlo
public class ResultadoSimulacion {
    private final String algoritmo;
    private final int marcosIniciales;
    private final List<Integer> secuencia;
    private final List<PasoSimulacion> pasos;
    private final int totalFallos;
    private final int totalAciertos;
    private final double tasaFallos;

    public ResultadoSimulacion(
            String algoritmo,
            int marcosIniciales,
            List<Integer> secuencia,
            List<PasoSimulacion> pasos
    ) {
        this.algoritmo = algoritmo;
        this.marcosIniciales = marcosIniciales;
        this.secuencia = Collections.unmodifiableList(new ArrayList<>(secuencia));
        this.pasos = Collections.unmodifiableList(new ArrayList<>(pasos));

        // Conteo único de aciertos/fallos para evitar incosistencias con la vista
        int aciertos = 0;
        int fallos = 0;
        for (PasoSimulacion paso : this.pasos) {
            if (paso.esAcierto()) {
                aciertos++;
            } else {
                fallos++;
            }
        }
        this.totalAciertos = aciertos;
        this.totalFallos = fallos;
        this.tasaFallos = this.secuencia.isEmpty()
                ? 0.0
                : (double) fallos / this.secuencia.size();
    }

    public String getAlgoritmo() {
        return algoritmo;
    }

    public int getMarcosIniciales() {
        return marcosIniciales;
    }

    public List<Integer> getSecuencia() {
        return secuencia;
    }

    public List<PasoSimulacion> getPasos() {
        return pasos;
    }

    public int getTotalFallos() {
        return totalFallos;
    }

    public int getTotalAciertos() {
        return totalAciertos;
    }

    public double getTasaFallos() {
        return tasaFallos;
    }

    public String getResumen() {
        return String.format(
                "%s | Marcos: %d | Referencias: %d | Fallos: %d | Aciertos: %d | Tasa de fallos: %.2f%%",
                algoritmo,
                marcosIniciales,
                secuencia.size(),
                totalFallos,
                totalAciertos,
                tasaFallos * 100.0
        );
    }
}