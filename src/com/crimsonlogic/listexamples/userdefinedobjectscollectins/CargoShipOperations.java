package com.crimsonlogic.listexamples.userdefinedobjectscollectins;
import java.util.ArrayList;
import java.util.Scanner;

public class CargoShipOperations {

    ArrayList<CargoShip> cargoShipList = new ArrayList<CargoShip>();
    CargoShip[] cargos = new CargoShip[5];
    Scanner sc = new Scanner(System.in);
    public void addCargoShip() {
//        System.out.println("Enter the number of Cargo Ships to add in the list");
//        CargoShip c = null;
//        int noOfCargoShips = sc.nextInt();
//        for (int i = 0; i < noOfCargoShips; i++) {
//            c = new CargoShip();
//            System.out.println("Enter the Cargo Ship Id");
//            c.setCargoShipId(sc.nextInt());
//
//            System.out.println("Enter the Name of  the cargo ship");
//            c.setCargoShipName(sc.next());
//
//            System.out.println("Enter the cargo ship capacity");
//            c.setCargoShipCapacity(sc.nextFloat());
//
//            cargoShipList.add(c);
//            System.out.println(cargoShipList);
//        }
//    }
//    public void compareCargoShipCapacity() {
//        CargoShip c = cargoShipList.get(0);
//        CargoShip c1 = cargoShipList.get(1);
//
//        if(c.equals(c1)){
//            System.out.println("Both cargo ships are same");
//        }else{
//            System.out.println("Both cargo ships is different");
//        }
//
//        if (c.getCargoShipCapacity() > c1.getCargoShipCapacity()) {
//            System.out.println(c.getCargoShipName() + " has more capacity than " + c1.getCargoShipName());
//
//        } else if (c.getCargoShipCapacity() < c1.getCargoShipCapacity()) {
//            System.out.println(c1.getCargoShipName() + " has more capacity than " + c.getCargoShipName());
//
//        } else {
//            System.out.println(c.getCargoShipName() + " and " + c1.getCargoShipName() + " have same capacity");
//        }
//    }
//
//    public void displayRequiredCargoShipDetails(){
//        System.out.println("Enter name of the cargo ship to display the details: ");
//        String name = sc.next();
//        boolean found=false;
//
//        try {
//            for(CargoShip c:cargoShipList) {
//                if (c.getCargoShipName().equalsIgnoreCase(name)) {
//                    System.out.println("details: " + c);
//                    found = true;
//                }
//            }
//            if(!found)   throw new CargoShipNotFoundException("Cargoship with name " + name + " is not found");
//
//        } catch (CargoShipNotFoundException e) {
//            System.out.println(e.getMessage());
//        }
//    }

    for(int i=0;i<cargos.length;i++){
        cargos[i] = new CargoShip();
        System.out.println("Enter cargo ship id: ");
        cargos[i].setCargoShipId(sc.nextInt());
        System.out.println("Enter Name for ship (" + cargos[i].getCargoShipId() + "): ");
        cargos[i].setCargoShipName(sc.next());
        System.out.println("Enter cargo ship capacity: ");
        cargos[i].setCargoShipCapacity(sc.nextFloat());
        System.out.println("CargoShips: "+cargos[i]);
    }
}


//    public void displayCArgoArrayOperations{
//        String s = cargoArray;
//        String[5] s = new String;
//        System.out.println("Enter the details");
//        for(int i= 0;i<s.length();i++){
//            s[i] = sc.next();
//        }
//
//    }
    // how to read the objects from the arraylist randomnly and display the details of the objects

//    public void displayRequiredCargoDetails(){
//        System.out.println("Enter the name of the cargo ship to display the details " );
//        String name = sc.next();
//        boolean flag = false;
//        CargoShip found = null;
//        for (CargoShip c : cargoShipList) {
//
//            if(c.getCargoShipName().equals(name)){
//                flag =true;
//                found = c;
//                break;
//            }else{
//                flag = false;
//            }
////            try{
////                if (c.getCargoShipName().equals(name)) {
////                    System.out.println("Ship Found");
////                    break;
////                } else {
////                    throw new CargoShipNotFoundException("Ship not found with " + name);
////                }
////            }
////            catch (RuntimeException | CargoShipNotFoundException e) {
////                System.out.println(e.getMessage());
////            }
//            try{
//                if(!flag){
//                    throw new CargoShipNotFoundException("Ship Not Found With "+ name);
//                }else{
//                    System.out.println("Ship Found");
//                }
//            }
//            catch(CargoShipNotFoundException e){
//                System.out.println(e.getMessage());
//            }
//        }
//    }






}
