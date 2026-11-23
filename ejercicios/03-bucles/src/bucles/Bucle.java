package bucles;

public class Bucle {
    public static void main(String[] args) {
        // Bucle for
        for (int i = 1; i <= 10; i++) {
            System.out.println("Iteración " + i);
        }
        System.out.println("Sale del bucle for");
        System.out.println("\n--------------------------------------------------\n");

        //En while se declara la variable antes del bucle y se incrementa dentro del bucle
        // Bucle while su estructura es: while(condición) {instrucciones}

        int counter = 1;
        int acumulador = 0;

        while(counter < 5) {
            
            System.out.println("La Iteración While: " + counter);
            acumulador = acumulador + counter;
            counter++;
            System.out.println("Acumulador es: " + acumulador + "\n");
        }
        System.out.println("Sale del bucle while");
        System.out.println("El acumulador es: " + acumulador);
        System.out.println("\n--------------------------------------------------\n");
        
        // Bucle do-while su estructura es: do {instrucciones} while(condición)

        int contador = 1;
        do {
            System.out.println("La Iteración Do-While: " + contador);
            contador++;

        } while(contador < 6);

    }

}
