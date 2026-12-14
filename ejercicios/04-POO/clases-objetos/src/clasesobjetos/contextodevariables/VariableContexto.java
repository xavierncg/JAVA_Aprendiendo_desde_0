package clasesobjetos.contextodevariables;

public class VariableContexto {

    public static void main(String[] args) {
        int number = 10; //Dato primitivo
        Integer numberWrapper = 10; //Clase envolvente o wrapper
        Integer numberWrapper2 = Integer.valueOf(40); //Clase envolvente o wrapper

        System.out.println("El valor del objeto es: " + numberWrapper2);
        if (true) {
            double size = 30.0;                                //Dato primitivo dentro de su contexto.
        }

        //size = 40.0; //Error de compilación, la variable size no es visible fuera del bloque if
    }
}
