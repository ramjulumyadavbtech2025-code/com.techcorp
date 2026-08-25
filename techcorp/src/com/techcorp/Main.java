package com.techcorp;
public class Main{
public static void main(String[] args) {
    Manager m = new Manager("Alice",80000);
    Intern i = new Intern("Bob",30000);
    m.displayEmployeeDetails();
    i.displayEmployeeDetails();
}
}

