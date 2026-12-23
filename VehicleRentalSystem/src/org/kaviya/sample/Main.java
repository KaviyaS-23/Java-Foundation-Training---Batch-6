package org.kaviya.sample;

public class Main{
    public static void main(String[] args){
        Customer c1=new Customer("Arun","C101");
        Customer c2=new Customer("Priya","C102");
        Customer c3=new Customer("Rahul","C103");

        Vehicle v1=new Car("TN01AB1234",5);
        Vehicle v2=new Bike("TN02CD5678",150);
        Vehicle v3=new Van("TN03EF9012",1000);

        Rental r1=new Rental(v1,c1,3,1);
        Rental r2=new Rental(v2,c2,5,2);
        Rental r3=new Rental(v3,c3,2,1);

        System.out.println("Vehicle Rental System");
        r1.displayRental();
        r2.displayRental();
        r3.displayRental();

    }
}
