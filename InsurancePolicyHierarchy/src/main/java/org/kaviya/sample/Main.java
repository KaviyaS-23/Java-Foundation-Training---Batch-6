package org.kaviya.sample;

public class Main{
    public static void main(String[] args){
        Policy[] policies={
                new MotorPolicy("M101",PolicyStatus.ACTIVE,500000,3),
                new MotorPolicy("M102",PolicyStatus.DRAFT,800000,7),
                new MotorPolicy("M103",PolicyStatus.ACTIVE,600000,2),
                new HealthPolicy("H101",PolicyStatus.ACTIVE,25,500000),
                new HealthPolicy("H102",PolicyStatus.LAPSED,55,800000),
                new TravelPolicy("T101",PolicyStatus.ACTIVE,10,200000),
                new TravelPolicy("T102",PolicyStatus.CANCELLED,15,300000),
                new HomePolicy("HM101",PolicyStatus.ACTIVE,4000000)
        };
        System.out.println("Policy Details");
        for(Policy p:policies){
            p.display();
            System.out.println();
        }

        double[][] monthlyCollection={{10000,12000,15000}, {20000,18000,22000}, {15000,17000,19000}};
        System.out.println("Monthly Collection");
        for(int i=0;i<monthlyCollection.length;i++){
            double total=0;
            for(int j=0;j<monthlyCollection[i].length;j++){
                total+=monthlyCollection[i][j];
            }
            System.out.println("Region "+(i+1)+" Total: "+total);
        }

        // TASK 4: Jagged Array - Branch collection
        double[][] branchCollection={{10000,12000}, {15000,18000,20000}, {11000,13000,14000,16000}};
        System.out.println("\nBranch Collection");
        for(int i=0;i<branchCollection.length;i++){
            double total=0;
            for(int j=0;j<branchCollection[i].length;j++){
                total+=branchCollection[i][j];
            }
            System.out.println("Region "+(i+1)+" Total: "+total);
        }

    }
}
