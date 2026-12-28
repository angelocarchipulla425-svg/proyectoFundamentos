package algoritmos;


import java.util.List;

import modelo.ResultadoSimulacion;

public interface ReemplazoAlgoritmo {
    ResultadoSimulacion simular(List<Integer> secuencia, int numMarcos);
}