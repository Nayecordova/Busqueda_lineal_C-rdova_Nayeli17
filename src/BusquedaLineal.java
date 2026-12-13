public class BusquedaLineal {

    // TODO 1: Implementar búsqueda lineal contando comparaciones y midiendo tiempo
    // Recorre datos[0..datos.length-1]. Si encuentra objetivo, retorna ResultadoBusqueda(i, comparaciones, tiempoNanos)
    // Si no encuentra objetivo, retorna ResultadoBusqueda(-1, comparaciones, tiempoNanos)
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicio = System.nanoTime();
        int comparaciones = 0;

        if (datos != null) {
            for (int i = 0; i < datos.length; i++) {
                comparaciones++;
                if (datos[i] == objetivo) {
                    long tiempoNanos = System.nanoTime() - inicio;
                    return new ResultadoBusqueda(i, comparaciones, tiempoNanos);
                }
            }
        }

        long tiempoNanos = System.nanoTime() - inicio;
        return new ResultadoBusqueda(-1, comparaciones, tiempoNanos);
    }
}