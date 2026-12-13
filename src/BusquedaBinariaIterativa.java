public class BusquedaBinariaIterativa {

    // TODO 2: Implementar búsqueda binaria iterativa sobre un arreglo ordenado
    // Usa inicio = 0, fin = datos.length - 1, while (inicio <= fin) y medio = inicio + (fin - inicio) / 2
    // Cuenta cada comparación y mide el tiempo total con System.nanoTime()
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long tiempoInicio = System.nanoTime();
        int comparaciones = 0;

        if (datos != null) {
            int inicio = 0;
            int fin = datos.length - 1;

            while (inicio <= fin) {
                int medio = inicio + (fin - inicio) / 2;
                comparaciones++;

                if (datos[medio] == objetivo) {
                    long tiempoNanos = System.nanoTime() - tiempoInicio;
                    return new ResultadoBusqueda(medio, comparaciones, tiempoNanos);
                } else if (datos[medio] < objetivo) {
                    inicio = medio + 1;
                } else {
                    fin = medio - 1;
                }
            }
        }

        long tiempoNanos = System.nanoTime() - tiempoInicio;
        return new ResultadoBusqueda(-1, comparaciones, tiempoNanos);
    }
}