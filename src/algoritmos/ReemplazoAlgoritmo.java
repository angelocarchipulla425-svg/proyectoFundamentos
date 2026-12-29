package algoritmos;


import java.util.List;

import modelo.ResultadoSimulacion;

// Es el contrato comun (aplicando el polimorfismo): el controlador 
// llama a simular() sin acoplarse a una clase
public interface ReemplazoAlgoritmo {
    ResultadoSimulacion simular(List<Integer> secuencia, int numMarcos);
}