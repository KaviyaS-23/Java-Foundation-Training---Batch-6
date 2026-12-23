package org.kaviya.sample;

class Customer{
    private String customerName;
    private String customerId;

    public Customer(String customerName,String customerId){
        if(customerName==null || customerName.isBlank()){
            throw new IllegalArgumentException("Invalid Customer Name");
        }
        this.customerName=customerName;
        this.customerId=customerId;
    }
    public String getCustomerName(){
        return customerName;
    }
    public String getCustomerId(){
        return customerId;
    }
}

// Rental class
public class Rental{
    private Vehicle vehicle;
    private Customer customer;
    private int days;
    private int lateDays;

    public Rental(Vehicle vehicle,Customer customer,int days,int lateDays){
        if(vehicle==null || customer==null){
            throw new IllegalArgumentException("Vehicle and Customer required");
        }

        if(days<=0 || lateDays<0){
            throw new IllegalArgumentException("Invalid rental days");
        }
        this.vehicle=vehicle;
        this.customer=customer;
        this.days=days;
        this.lateDays=lateDays;
    }
    public double calculateRentalAmount(){
        double rent=vehicle.getDailyRate()*days;
        double lateCharge=vehicle.lateFee(lateDays);
        double insurance=0;
        if(vehicle instanceof Insurable){
            insurance=((Insurable)vehicle).calculateInsurance();
        }
        return rent+lateCharge+insurance;
    }

    public void displayRental(){
        System.out.println("\nCustomer: "+customer.getCustomerName());
        System.out.println("Customer ID: "+customer.getCustomerId());
        System.out.println("Vehicle: "+vehicle.getVehicleType());
        System.out.println("Registration: "+vehicle.getRegistrationNumber());
        System.out.println("Rental Days: "+days);
        System.out.println("Daily Rate: "+vehicle.getDailyRate());
        System.out.println("Late Fee: "+vehicle.lateFee(lateDays));

        if(vehicle instanceof Insurable){
            System.out.println("Insurance: "+((Insurable)vehicle).calculateInsurance());
        }
        else{
            System.out.println("Insurance: Not applicable");
        }

        System.out.println("Total Amount: "+calculateRentalAmount());
    }
}
