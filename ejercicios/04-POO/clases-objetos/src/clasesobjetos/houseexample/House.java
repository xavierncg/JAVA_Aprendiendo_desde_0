package clasesobjetos.houseexample;

public class House {  //clase

    private int doors;
    private int windows;      //Atributos
    private double size;
    //Concepto de sobreCarga Estudiar.

    public House() {
        //Metodo Constructor Vacio
    }

    public House(int doors, double size, int windows) {
        this.doors = doors;
        this.size = size;               //Metodo constructor para inicializar objeto.
        this.windows = windows;
    }

    public int getDoors() {
        return doors;
    }

    public int getWindows() {
        return windows;
    }

    public double getSize() {
        return size;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public void setWindows(int windows) {
        this.windows = windows;
    }

    public void setSize(double size) {
        this.size = size;
    }

    //metodos
    void openDoor() {
        System.out.println("La puerta esta abierta abierta ");
    }

    double calculateArea() {
        return size * size;
    }

}
