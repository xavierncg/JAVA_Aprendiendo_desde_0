package clasesobjetos.houseexample;

public class House {  //clase

    int doors;
    int windows;      //Atributos
    double size;

    //metodos
    void openDoor() {
        System.out.println("La puerta esta abierta");
    }

    double calculateArea() {
        return size * size;
    }

}
