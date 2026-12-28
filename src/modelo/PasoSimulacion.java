package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
            Integer paginaReemplazada,
            int indiceReemplazo
    ) {
        this.paginaReferenciada = paginaReferenciada;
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