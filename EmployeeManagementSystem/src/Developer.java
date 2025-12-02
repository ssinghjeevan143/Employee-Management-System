package OOPs.EmployeeManagementSystem;

public class Developer extends Employee implements work{
    private double overtime;

    public Developer(int id, String name, double baseSalary, double overtime) {
        super(id, name, baseSalary);
        this.overtime = overtime;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + overtime;
    }

    @Override
    public String getRole() {
        return "Developer";
    }

    @Override
    public void Work() {
        System.out.println("Developing the project");
    }
}
