package clasesobjetos.claseswrapper;

public class ClassWrapper {

    public static void main(String[] args) {
        //Clase envolvente o wrapper
        int number = 10; //Dato primitivo
        Integer numberWrapper = 10; //Clase envolvente o wrapper
        Integer numberWrapper2 = Integer.valueOf(40); //Clase envolvente o wrapper

        System.out.println("El valor del objeto es: " + numberWrapper2);
    }

}
