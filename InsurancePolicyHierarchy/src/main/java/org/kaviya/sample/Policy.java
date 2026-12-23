package org.kaviya.sample;

public abstract class Policy{
    private String policyNumber;
    private PolicyStatus status;

    public Policy(String policyNumber,PolicyStatus status){
        setPolicyNumber(policyNumber);
        this.status=status;
    }
    public void setPolicyNumber(String policyNumber){
        if(policyNumber==null || policyNumber.isBlank()){
            throw new IllegalArgumentException("Invalid Policy Number");
        }
        this.policyNumber=policyNumber;
    }
    public String getPolicyNumber(){
        return policyNumber;
    }
    public PolicyStatus getStatus(){
        return status;
    }

    public abstract double calculatePremium();
    public void display(){
        System.out.println("Policy Number: "+policyNumber);
        System.out.println("Status: "+status);
        System.out.println("Premium: "+calculatePremium());
    }
}


class MotorPolicy extends Policy{

    private double vehicleValue;
    private int vehicleAge;

    public MotorPolicy(String number,PolicyStatus status,double vehicleValue,int vehicleAge){
        super(number,status);
        this.vehicleValue=vehicleValue;
        this.vehicleAge=vehicleAge;
    }

    @Override
    public double calculatePremium(){
        return vehicleValue*0.03+(vehicleAge>5?2000:1000);
    }
}


class HealthPolicy extends Policy{

    private int age;
    private double coverage;

    public HealthPolicy(String number,PolicyStatus status,int age,double coverage){
        super(number,status);
        this.age=age;
        this.coverage=coverage;
    }

    @Override
    public double calculatePremium(){
        return coverage*0.02+(age>50?5000:2000);
    }
}


class TravelPolicy extends Policy{

    private int days;
    private double coverage;

    public TravelPolicy(String number,PolicyStatus status,int days,double coverage){
        super(number,status);
        this.days=days;
        this.coverage=coverage;
    }

    @Override
    public double calculatePremium(){
        return days*200+coverage*0.005;
    }
}

class HomePolicy extends Policy{

    private double propertyValue;

    public HomePolicy(String number,PolicyStatus status,double propertyValue){
        super(number,status);
        this.propertyValue=propertyValue;
    }

    @Override
    public double calculatePremium(){
        return propertyValue*0.01;
    }
}
