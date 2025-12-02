package OOPs.EmployeeManagementSystem;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "employees.dat";
    public static void save(ArrayList<Employee>list) {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
            out.writeObject(list);
            System.out.println("DATA SAVED SUCCESSFULLY.");
        } catch (IOException e) {
            System.out.println("Error while saving"+ e.getMessage());
        }
    }

    public static ArrayList<Employee> load() {
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Employee>) in.readObject();
        }
        catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}
