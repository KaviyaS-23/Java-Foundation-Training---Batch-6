package org.kaviya.sample;
import java.util.*;

public class InsurancePremium {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Applicant> applicants=new ArrayList<>();

        for(int i=1;i<=8;i++){
            System.out.println("\nApplicant "+i);

            System.out.print("Enter applicant name: ");
            String name=sc.nextLine();

            System.out.print("Enter age: ");
            int age=sc.nextInt();

            System.out.print("Are you a smoker? (true/false): ");
            boolean smoker=sc.nextBoolean();

            System.out.print("Enter height in metres: ");
            double height=sc.nextDouble();

            System.out.print("Enter weight in kg: ");
            double weight=sc.nextDouble();

            System.out.print("Enter policy term(5/10/15): ");
            int term=sc.nextInt();
            sc.nextLine();

            applicants.add(new Applicant(i,name,age,smoker,height,weight,term));
        }

        // Task 4 - Enhanced for loop
        batch:
        for(Applicant person:applicants){
            System.out.println("Applicant: "+person.name);

            if(person.age<18||person.age>60||person.height<=0||person.weight<=0){
                System.out.println("Ineligible Applicant!");
                System.out.println("Batch validation stopped.");
                break batch;
            }

            // Task 2 - BMI calculation
            double bmi=person.weight/(person.height*person.height);
            System.out.printf("BMI: %.2f%n",bmi);

            String category;
            double loading;

            if(bmi<18.5){
                category="Underweight";
                loading=5;
            }
            else{
                if(bmi<25){
                    category="Normal";
                    loading=0;
                }
                else{
                    if(bmi<30){
                        category="Overweight";
                        loading=10;
                    }
                    else{
                        category="Obese";
                        loading=20;
                    }
                }
            }

            System.out.println("BMI Category: "+category);
            System.out.println("Loading: "+loading+"%");

            // Task 3 - Base premium using switch expression
            double basePremium=switch(Integer.valueOf(person.age)){
                case Integer a when a>=18 && a<=30->5000;
                case Integer a when a>=31 && a<=45->7000;
                case Integer a when a>=46 && a<=60->10000;
                default->15000;
            };

            // Term charge
            double termCharge=switch(person.term){
                case 5->500;
                case 10->1000;
                case 15->1500;
                default->2000;
            };

            // High risk condition
            boolean highRisk;
            if(person.smoker||(bmi>=30 && person.age>45)){
                highRisk=true;
            }
            else{
                highRisk=false;
            }

            double extraLoading;
            if(highRisk){
                extraLoading=15;
            }
            else{
                extraLoading=0;
            }

            double finalPremium=basePremium+ (basePremium*loading/100)+ (basePremium*extraLoading/100)+termCharge;

            System.out.println("Base Premium: "+basePremium);
            System.out.println("Term Charge: "+termCharge);
            System.out.println("High Risk: "+highRisk);
            System.out.println("Extra Loading: "+extraLoading+"%");
            System.out.println("Final Premium: Rs."+finalPremium);
        }
        System.out.println("\nBatch validation completed.");
        sc.close();
    }
}

/*
Task 5

1. Stack Memory
- Stack memory stores local variables and method execution details.
- Variables such as age,height,weight,bmi,loading and finalPremium store their values in the method's stack frame.
- When a method finishes execution,its stack frame is removed.

2. Heap Memory
- Heap memory stores objects.
- In our project, Applicant objects and ArrayList object is stored in heap memory.
- Each Applicant object contains details such as name, age, height, weight and policy term.

 */