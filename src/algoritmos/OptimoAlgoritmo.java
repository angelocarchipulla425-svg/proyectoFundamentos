package algoritmos;

import java.util.ArrayList;
import java.util.List;

import modelo.PasoSimulacion;
import modelo.ResultadoSimulacion;

public class OptimoAlgoritmo implements ReemplazoAlgoritmo {

    @Override
    public ResultadoSimulacion simular(List<Integer> secuencia, int numMarcos) {
        if (secuencia == null) {
            throw new IllegalArgumentException("La secuencia no puede ser nula.");
        }
        if (numMarcos <= 0) {
            throw new IllegalArgumentException("El número de marcos debe ser mayor que 0.");
        }

        List<Integer> marcos = new ArrayList<>(numMarcos);
        List<PasoSimulacion> pasos = new ArrayList<>(secuencia.size());

        for (int i = 0; i < secuencia.size(); i++) {
            int pagina = secuencia.get(i);

            if (marcos.contains(pagina)) {
                pasos.add(new PasoSimulacion(pagina, marcos, true, null, -1));
                continue;
            }

            Integer reemplazada = null;
            int indiceReemplazo = -1;

            if (marcos.size() < numMarcos) {
                marcos.add(pagina);
            } else {
                indiceReemplazo = buscarIndiceMasLejano(marcos, secuencia, i + 1);
                reemplazada = marcos.get(indiceReemplazo);
                marcos.set(indiceReemplazo, pagina);
            }

            pasos.add(new PasoSimulacion(pagina, marcos, false, reemplazada, indiceReemplazo));
        }

        return new ResultadoSimulacion("Óptimo", numMarcos, secuencia, pasos);
    }

    private int buscarIndiceMasLejano(List<Integer> marcos, List<Integer> secuencia, int inicioBusqueda) {
        int indiceElegido = 0;
        int distanciaMaxima = -1;

        for (int i = 0; i < marcos.size(); i++) {
            int paginaActual = marcos.get(i);
            int siguienteAparicion = Integer.MAX_VALUE;

            for (int j = inicioBusqueda; j < secuencia.size(); j++) {
                if (secuencia.get(j) == paginaActual) {
                    siguienteAparicion = j - inicioBusqueda;
                    break;
                }
            }
            // si n unca vuelve a aparecer sería candidata ideal para salir
            if (siguienteAparicion == Integer.MAX_VALUE) {
                return i;
            }

            if (siguienteAparicion > distanciaMaxima) {
                distanciaMaxima = siguienteAparicion;
                indiceElegido = i;
            }
        }

        return indiceElegido;
    }
}