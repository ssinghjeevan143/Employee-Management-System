package OOPs.EmployeeManagementSystem;

import java.io.Serializable;

public class Project implements Serializable {
    private String projectName;

    public Project(String projectName){
        this.projectName= projectName;
    }

    public String toString(){
        return projectName;
    }
}
