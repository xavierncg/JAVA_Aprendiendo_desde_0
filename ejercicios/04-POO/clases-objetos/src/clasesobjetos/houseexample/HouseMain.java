package clasesobjetos.houseexample;

public class HouseMain {

    public static void main(String[] args) {
        //objeto1
        House myHouse = new House();
        myHouse.doors = 2;
        myHouse.windows = 4;
        myHouse.size = 10;

        //Objeto 2
        House myHouse2 = new House();
        myHouse2.doors = 2;
        myHouse2.windows = 6;
        myHouse2.size = 30;

        System.out.println("La cantidad de puertas de la casa es: " + myHouse2.doors);
        myHouse.openDoor();
        double area = myHouse2.calculateArea();

        System.out.println("El area de la casa es: " + area);
    }
}
