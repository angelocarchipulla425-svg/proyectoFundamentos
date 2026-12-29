package algoritmos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import modelo.PasoSimulacion;
import modelo.ResultadoSimulacion;

public class LRUAlgoritmo implements ReemplazoAlgoritmo {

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
        Map<Integer, Integer> ultimoUso = new HashMap<>(); // Página -> ultimo indice de tiempo usado

        for (int tiempo = 0; tiempo < secuencia.size(); tiempo++) {
            int pagina = secuencia.get(tiempo);

            if (marcos.contains(pagina)) {
                ultimoUso.put(pagina, tiempo); // refresca recencia en acierto
                pasos.add(new PasoSimulacion(pagina, marcos, true, null, -1));
                continue;
            }

            Integer reemplazada = null;
            int indiceReemplazo = -1;

            if (marcos.size() < numMarcos) {
                marcos.add(pagina);
            } else {
                // busca la pagina en marco con el instante de uso mas viejo
                indiceReemplazo = 0;
                int menorTiempo = ultimoUso.getOrDefault(marcos.get(0), Integer.MIN_VALUE);

                for (int i = 1; i < marcos.size(); i++) {
                    int t = ultimoUso.getOrDefault(marcos.get(i), Integer.MIN_VALUE);
                    if (t < menorTiempo) {
                        menorTiempo = t;
                        indiceReemplazo = i;
                    }
                }

                reemplazada = marcos.get(indiceReemplazo);
                ultimoUso.remove(reemplazada);
                marcos.set(indiceReemplazo, pagina);
            }

            ultimoUso.put(pagina, tiempo);
            pasos.add(new PasoSimulacion(pagina, marcos, false, reemplazada, indiceReemplazo));
        }

        return new ResultadoSimulacion("LRU", numMarcos, secuencia, pasos);
    }
}