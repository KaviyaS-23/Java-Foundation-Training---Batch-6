package org.kaviya.sample;

public interface Insurable{
    double calculateInsurance();
    default boolean isInsurable(){
        return true;
    }
}
