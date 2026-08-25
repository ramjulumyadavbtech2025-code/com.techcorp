package com.techcorp;

final class Intern extends Employee{
    Intern(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }
    @Override
    String getRole(){
        return "Intern";
    }
    @Override
    public double calculateBonus(){
        return 500.0;
    }
}


