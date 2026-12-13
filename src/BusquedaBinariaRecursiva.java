public class BusquedaBinariaRecursiva {

    private long comparaciones;

    // TODO 3: Implementar búsqueda binaria recursiva llamando al método auxiliar
    // Mide el tiempo con System.nanoTime() desde buscar() y acumula las comparaciones
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        comparaciones = 0;
        long tiempoInicio = System.nanoTime();

        int indice = -1;
        if (datos != null && datos.length > 0) {
            indice = buscarRecursivo(datos, objetivo, 0, datos.length - 1);
        }

        long tiempoNanos = System.nanoTime() - tiempoInicio;
        return new ResultadoBusqueda(indice, (int) comparaciones, tiempoNanos);
    }

    private int buscarRecursivo(int[] datos, int objetivo, int inicio, int fin) {
        if (inicio > fin) {
            return -1;
        }

        int medio = inicio + (fin - inicio) / 2;
        comparaciones++;

        if (datos[medio] == objetivo) {
            return medio;
        } else if (datos[medio] < objetivo) {
            return buscarRecursivo(datos, objetivo, medio + 1, fin);
        } else {
            return buscarRecursivo(datos, objetivo, inicio, medio - 1);
        }
    }
}