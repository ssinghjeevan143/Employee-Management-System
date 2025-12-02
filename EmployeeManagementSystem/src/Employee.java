package OOPs.EmployeeManagementSystem;

import java.io.Serializable;

abstract class Employee implements Serializable {
    protected int id;
    protected String name;
    protected double baseSalary;

    public Employee(int id, String name, double baseSalary){
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public abstract double calculateSalary();

    public abstract String getRole();

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", Salary=" + calculateSalary() +
                ", Role: "+ getRole()+
                '}';
    }
}
