package OOPs.EmployeeManagementSystem;

public class Manager extends Employee implements work {
    private double bonus;
    public Manager(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public void Work() {
        System.out.println(name+ " is managing the team");
    }
}
