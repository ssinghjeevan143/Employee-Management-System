package OOPs.EmployeeManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class main {
    static ArrayList<Employee> employees = FileHandler.load();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while(true){
            System.out.println("\n==============EMPLOYEE MANAGEMENT SYSTEM=============");
            System.out.println("1.ADD MANAGER");
            System.out.println("2.ADD DEVELOPER");
            System.out.println("3.DISPLAY ALL EMPLOYEES");
            System.out.println("4.SEARCH EMPLOYEE BY ID");
            System.out.println("5.DELETE EMPLOYEE");
            System.out.println("6.UPDATE SALARY");
            System.out.println("7.SAVE & EXIT");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice){
                case 1 -> addManager();
                case 2 -> addDeveloper();
                case 3 -> displayAll();
                case 4 -> searchEmployee();
                case 5 -> deleteEmployee();
                case 6 -> updateSalary();
                case 7 ->{
                    FileHandler.save(employees);
                    System.out.println("Exiting..");
                    return;
                }
                default -> System.out.println("INVALID CHOICE");
            }
        }
    }
    static void addManager(){
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter baseSalary: ");
        double salary = sc.nextDouble();
        System.out.println("Enter bonus: ");
        double bonus = sc.nextDouble();

        employees.add(new Manager(id,name,salary,bonus));
        System.out.println("Manager added sucessfully");
    }

    static void addDeveloper(){
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter baseSalary: ");
        double salary = sc.nextDouble();
        System.out.println("Enter ovrtime: ");
        double overtime = sc.nextDouble();

        employees.add(new Developer(id,name,salary,overtime));
        System.out.println("Developer added sucessfully");
    }

    static void displayAll(){
        if(employees.isEmpty()){
            System.out.println("No Employee found");
            return;
        }
        for(Employee e : employees){
            System.out.println(e);
        }

    }

    static void searchEmployee(){
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        for(Employee e : employees){
            if(e.getId() == id){
                System.out.println("Employee Found "+ e);
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    static void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        employees.removeIf(e -> e.getId() == id);
        System.out.println("✔ Employee deleted.");
    }


    static void updateSalary() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();

        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.print("Enter New Base Salary: ");
                double sal = sc.nextDouble();
                e.baseSalary = sal;
                System.out.println("✔ Salary updated.");
                return;
            }
        }
        System.out.println(" ID not found.");
    }
}
