y si creo una clase, y luego creo un objeto.
pero en la clase no intrego el toString.
estaria mal?

Respuesta dada por Chatgpt, para entender el toString y su importancia.

No, no está mal en absoluto. De hecho, es perfectamente válido crear una clase, instanciar objetos y trabajar con ellos sin implementar toString().

Lo importante es entender cuándo te conviene utilizarlo.

1. Crear una clase sin toString()
Por ejemplo, tenemos nuestra clase Persona:

public class Persona {

    private String name;
    private int age;

    public Persona(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

Creamos un objeto:

public class Main {

    public static void main(String[] args) {

        Persona persona = new Persona("Xavier", 25);

        System.out.println(persona.getName());
        System.out.println(persona.getAge());
    }
}

Resultado:

Xavier
25
Todo funciona correctamente. No necesitas toString().

2. ¿Qué sucede si imprimes directamente el objeto?
Persona persona = new Persona("Xavier", 25);

System.out.println(persona);

Obtendrás algo parecido a:

Persona@5acf9800
Esto sucede porque Java utiliza el toString() heredado de Object.

No significa que tu clase esté mal construida.

3. ¿Cuándo conviene implementar toString()?
Situación

¿Necesitas toString()?

Crear objetos

No

Utilizar constructores

No

Utilizar getters y setters

No

Trabajar con encapsulamiento

No

Mostrar información completa de un objeto

Recomendable

Depurar objetos

Muy recomendable

Mostrar objetos dentro de un ArrayList

Recomendable

4. Un ejemplo práctico con ArrayList
Imagina que tienes una lista de personas:

List<Persona> personas = new ArrayList<>();

personas.add(new Persona("Xavier", 25));
personas.add(new Persona("Nelson", 30));

System.out.println(personas);

Sin sobrescribir toString(), Java mostrará las representaciones predeterminadas de cada objeto.

Si implementas toString(), podrás obtener algo mucho más legible:

[
    Persona{name='Xavier', age=25},
    Persona{name='Nelson', age=30}
]
5. Qué debes recordar como programador Java
toString() no es obligatorio.

Es un método heredado de Object.

Puedes sobrescribirlo utilizando @Override.

Permite personalizar cómo se representa un objeto como texto.

No es un requisito para crear clases ni instanciar objetos.

Mi consejo: no implementes toString() por obligación en todas tus clases. Utilízalo cuando necesites inspeccionar, depurar o mostrar información de tus objetos.

Eso también forma parte de escribir código limpio y aplicar buenas prácticas de POO.