package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Guarda el estado exacto de un ciclo de referencia 
public class PasoSimulacion {
    private final int paginaReferenciada;
    private final List<Integer> marcos;
    private final boolean esAcierto;
    private final Integer paginaReemplazada;
    private final int indiceReemplazo;

    public PasoSimulacion(
            int paginaReferenciada,
            List<Integer> marcos,
            boolean esAcierto,
            Integer paginaReemplazada, // null si hubo acierto o marco libre
            int indiceReemplazo // -1 si no hubo reemplazo
    ) {
        this.paginaReferenciada = paginaReferenciada;
        // copia inmutable, evita que la GUI altere por error el historial de pasos
        this.marcos = Collections.unmodifiableList(new ArrayList<>(marcos));
        this.esAcierto = esAcierto;
        this.paginaReemplazada = paginaReemplazada;
        this.indiceReemplazo = indiceReemplazo;
    }

    public int getPaginaReferenciada() {
        return paginaReferenciada;
    }

    public List<Integer> getMarcos() {
        return marcos;
    }

    public boolean esAcierto() {
        return esAcierto;
    }

    public Integer getPaginaReemplazada() {
        return paginaReemplazada;
    }

    public int getIndiceReemplazo() {
        return indiceReemplazo;
    }
}