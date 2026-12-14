package Strings.examplestring;

public class ExampleString {

  public static void main(String[] args) {
    String name = "John Doe";             //Los Strings son inmutables, no se pueden modificar          //Ambos están apuntando al mismo objeto en memoria o dentro del Pool String
    String name2 = "John Doe";            //Los Strings son inmutables, no se pueden modificar          //Ambos están apuntando al mismo objeto en memoria o dentro del Pool String

    String name3 = new String("John Doe");  //Al crear un String con un consctructor, se crea un nuevo objeto en memoria y queda fuera del Pool String, por lo que no se puede comparar con ==, sino con equals.

    System.out.println(name == name2); //true, porque ambos apuntan al la misma referencia de memoria, ya que son literales de String y se almacenan en el Pool String.
    System.out.println(name.equals(name2)); //true, porque tienen el mismo valor .equals
    System.out.println(name.equals(name3)); //true, porque tienen el mismo valor .equals() compara el contenido de los objetos, mientras que == compara las referencias de memoria.
    System.out.println(name == name3); //false, porque son dos objetos distintos
    
    System.out.println("Nombre: " + name.toUpperCase());

    System.out.println("Nombre: " + name);

    Person person = new Person("Nelson", "Caraballo");

    System.out.println(person.toString());

  }

}
