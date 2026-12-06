package clasesobjetos.houseexample;

public class HouseMain {

    public static void main(String[] args) {
        //objeto1
        House myHouse = new House();
        myHouse.setDoors(4);
        myHouse.setWindows(5);
        myHouse.setSize(10);

        //Objeto 2
        House myHouse2 = new House(3, 5, 6);
        System.out.println("La cantidad de puertas de la casa es: " + myHouse2.getDoors());
        myHouse.openDoor();
        double area = myHouse2.calculateArea();
        System.out.println("El area de la casa es: " + area);

    }
}
