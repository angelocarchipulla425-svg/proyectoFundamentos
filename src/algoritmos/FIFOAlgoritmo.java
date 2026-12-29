package algoritmos;

import java.util.ArrayList;
import java.util.List;

import modelo.PasoSimulacion;
import modelo.ResultadoSimulacion;

public class FIFOAlgoritmo implements ReemplazoAlgoritmo {

    @Override
    public ResultadoSimulacion simular(List<Integer> secuencia, int numMarcos) {
        validarParametros(secuencia, numMarcos);

        List<Integer> marcos = new ArrayList<>(numMarcos);
        List<PasoSimulacion> pasos = new ArrayList<>(secuencia.size());
        int punteroFIFO = 0; // Apunta al marco que entró más antiguo

        for (int pagina : secuencia) {
            int indiceExistente = marcos.indexOf(pagina);
            if (indiceExistente != -1) { // hit, no cambia el orden FIFO
                pasos.add(new PasoSimulacion(pagina, marcos, true, null, -1));
                continue;
            }

            Integer reemplazada = null;
            int indiceReemplazo = -1;

            if (marcos.size() < numMarcos) {
                marcos.add(pagina); // aún hay espacio libre
            } else {
                indiceReemplazo = punteroFIFO;
                reemplazada = marcos.get(indiceReemplazo);
                marcos.set(indiceReemplazo, pagina);
                punteroFIFO = (punteroFIFO + 1) % numMarcos; // avance circular
            }

            pasos.add(new PasoSimulacion(pagina, marcos, false, reemplazada, indiceReemplazo));
        }

        return new ResultadoSimulacion("FIFO", numMarcos, secuencia, pasos);
    }

    private void validarParametros(List<Integer> secuencia, int numMarcos) {
        if (secuencia == null) {
            throw new IllegalArgumentException("La secuencia no puede ser nula.");
        }
        if (numMarcos <= 0) {
            throw new IllegalArgumentException("El número de marcos debe ser mayor que 0.");
        }
    }
}