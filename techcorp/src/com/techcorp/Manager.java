package com.techcorp;

public class Manager extends Employee{
    Manager(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }
    @Override
    String getRole(){
        return "Manager";
    };
    @Override
    public double calculateBonus(){
        return 0.2*baseSalary;
    }
    
}

