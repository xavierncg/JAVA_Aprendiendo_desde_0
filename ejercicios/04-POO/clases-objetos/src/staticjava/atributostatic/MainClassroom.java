package staticjava.atributostatic;

public class MainClassroom {

    public static void main(String[] args) {
      Classroom student1 = new Classroom("Juan");
      Classroom student2 = new Classroom("Maria");

      student1.mostrarInformacion();
      student2.mostrarInformacion();

      Classroom.setSchoolName("Escuela de Java atributo static");  //Finalmente, cambiamos el nombre de la escuela usando el método estático setSchoolName
      //Debemos llamar al método estático usando el nombre de la clase, no de un objeto. (Classroom.setSchoolName(...))

      student1.mostrarInformacion();
      student2.mostrarInformacion();

      //También podemos obtener el nombre de la escuela usando el método estático getSchoolName
      //Dato importante el Atributo static pertenece a la clase y no a los objetos, por lo que podemos acceder a él sin necesidad de crear un objeto de la clase.
      //Al modificarlo, se modifica para todos los objetos de la clase, ya que es un atributo compartido por todos ellos.
      //A diferencia de los atributos de instancia, que son únicos para cada objeto, los atributos estáticos son compartidos por todos los objetos de la clase.
      //En este caso, el atributo schoolName es un atributo estático, por lo que su valor es compartido por todos los objetos de la clase Classroom.
      //Ejemplo new student1 es un atributo de instancia, por lo que su valor es único para cada objeto, mientras que schoolName es un atributo estático, por lo que su valor es compartido por todos los objetos de la clase Classroom.
    }

}
