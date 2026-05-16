public class Main {

    // Método genérico estático que busca un elemento en un arreglo
    public static <T> int buscar(T[] arr, T valor) {
        if (arr == null || valor == null) {
            return -1;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(valor)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        // Prueba con arreglo de Strings
        System.out.println("=== Prueba con Strings ===");
        String[] nombres = {"Juan", "María", "Pedro", "Ana", "Carlos"};

        String nombreBuscar1 = "María";
        int indice1 = buscar(nombres, nombreBuscar1);
        System.out.println("Buscando: " + nombreBuscar1);
        System.out.println("Índice encontrado: " + indice1);
        if (indice1 != -1) {
            System.out.println("Elemento encontrado: " + nombres[indice1]);
        } else {
            System.out.println("Elemento no encontrado");
        }

        String nombreBuscar2 = "Laura";
        int indice2 = buscar(nombres, nombreBuscar2);
        System.out.println("\nBuscando: " + nombreBuscar2);
        System.out.println("Índice encontrado: " + indice2);
        if (indice2 != -1) {
            System.out.println("Elemento encontrado: " + nombres[indice2]);
        } else {
            System.out.println("Elemento no encontrado");
        }

        // Prueba con arreglo de Integers
        System.out.println("\n=== Prueba con Integers ===");
        Integer[] numeros = {10, 25, 30, 45, 50, 65};

        Integer numberBuscar1 = 45;
        int indice3 = buscar(numeros, numberBuscar1);
        System.out.println("Buscando: " + numberBuscar1);
        System.out.println("Índice encontrado: " + indice3);
        if (indice3 != -1) {
            System.out.println("Elemento encontrado: " + numeros[indice3]);
        } else {
            System.out.println("Elemento no encontrado");
        }

        Integer numberBuscar2 = 100;
        int indice4 = buscar(numeros, numberBuscar2);
        System.out.println("\nBuscando: " + numberBuscar2);
        System.out.println("Índice encontrado: " + indice4);
        if (indice4 != -1) {
            System.out.println("Elemento encontrado: " + numeros[indice4]);
        } else {
            System.out.println("Elemento no encontrado");
        }
    }
}
