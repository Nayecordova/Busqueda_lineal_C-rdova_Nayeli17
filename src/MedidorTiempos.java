import java.util.Locale;

public class MedidorTiempos {

    // TODO 4a: Crear un arreglo ordenado de tamaño indicado donde datos[i] = i * 2
    public int[] generarArregloOrdenado(int tamanio) {
        if (tamanio <= 0) {
            return new int[0];
        }
        int[] datos = new int[tamanio];
        for (int i = 0; i < tamanio; i++) {
            datos[i] = i * 2;
        }
        return datos;
    }

    // TODO 4b: Generar el arreglo, ejecutar lineal, binIter y binRec para el objetivo e imprimir resultados
    public void ejecutarComparativa(
            int tamanio,
            int objetivo,
            BusquedaLineal lineal,
            BusquedaBinariaIterativa binIter,
            BusquedaBinariaRecursiva binRec) {
        int[] datos = generarArregloOrdenado(tamanio);

        System.out.println("=== Comparativa para n=" + tamanio + ", objetivo=" + objetivo + " ===");
        imprimirResultado("Lineal", lineal.buscar(datos, objetivo));
        imprimirResultado("Binaria Iterativa", binIter.buscar(datos, objetivo));
        imprimirResultado("Binaria Recursiva", binRec.buscar(datos, objetivo));
    }

    public static void imprimirResultado(String nombre, ResultadoBusqueda res) {
        System.out.println(
                nombre
                        + " | indice=" + res.getIndice()
                        + " | comparaciones=" + res.getComparaciones()
                        + " | tiempo=" + String.format(Locale.US, "%.4f ms", res.getTiempoNanos() / 1_000_000.0)
        );
    }
}