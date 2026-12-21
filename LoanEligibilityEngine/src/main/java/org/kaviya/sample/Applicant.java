package org.kaviya.sample;

public class Applicant {
    int id;
    String name;
    int age;
    double income;
    double emi;
    int creditScore;
    String employmentType;
    int existingLoans;

    public Applicant(int id,String name,int age,double income,double emi,int creditScore,String employmentType,
                     int existingLoans){
        this.id=id;
        this.name=name;
        this.age=age;
        this.income=income;
        this.emi=emi;
        this.creditScore=creditScore;
        this.employmentType=employmentType;
        this.existingLoans=existingLoans;
    }
}
