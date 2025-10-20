package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        //Room
        Room firstRoom = new Room(2, 120, false, false);
        System.out.println("Number of beds: " + firstRoom.getNumberOfBeds());
        System.out.println("Price: " + firstRoom.getPrice());
        System.out.println("Available: " + firstRoom.isAvailable());

        //Reservation
        Reservation firstReservation= new Reservation("king",4,true);
        System.out.println("Price per night for your "+ firstReservation.getRoomType() +" room is: "+firstReservation.getPrice());
        System.out.println("Total price is: "+firstReservation.getReservationTotal()+" for "+firstReservation.getNumberOfNights()+" nights");

        //Employee
        Employee employee1= new Employee(1,"Nauman","IT",18.36,45.78);
        System.out.println("Employee: "+employee1.getName());
        System.out.printf("You worked %,.2f regular hours and %,.2f overtime hours%n",employee1.getRegularHours(),employee1.getOvertimeHours());
        System.out.printf("Your pay is: $%,.2f%n",employee1.getTotalPay());

    }
}
