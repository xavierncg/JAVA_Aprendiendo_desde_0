
* Crear una Clase tiene sus reglas o estructura

Imaginemos un plano en el cual
---------------------------------------
|      Nombre de la clase             |  --> Generalmente al crear el archivo aca ira el nombre de la clase.
---------------------------------------      como regla el nombre es en singular y la primera letra en Mayuscula.
|    Aca Van los Tributos             |
|                                     |  --> Aca definimos los atributos que necesitaremos
|                                     |
---------------------------------------
---------------------------------------
|     Aca Van los Metodos             |
|        Constructores                | --> Los metodos Getter y Setter nos ayudaran a manejar mejor el codigo
|       getter y setter               |     controlando como accedemos o modificaremos los valores de el objeto
---------------------------------------   instanciado.
---------------------------------------
|     Aca Van los Metodos             |
|       de la clase que               | --> Los metodos nos permitiran definir el comportamiento del objeto
|  estableceran el comprotamiento     |     y metodos que nos permitan definir como se comportara el objeto
---------------------------------------


Ejemplo en codigo:

class Hosue{                         --> Nombre en singular y la primera letra es en mayuscula
    //atributos

    String color;
    int rooms;
    double size;

    //Metodo getter y setter

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public int getRooms(){
        return rooms;
    }

    public void setRooms(int rooms){
        this.rooms = rooms;
    }

    public double getSize(){
        return size;
    }

    public void setSize(double size){
        this.size = size;
    }


    //Metodo

    public void mostrarInformacion(){
        System.out.println("Tamano de casa " + size)
    }

}