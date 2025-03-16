package DataModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.io.Serializable;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private int idEmployee;
    private String name;
    private List<Task> tasks;

    public Employee(int idEmployee, String name) {
        this.idEmployee = idEmployee;
        this.name = name;
        this.tasks = new ArrayList<>();
    }

    public int getIdEmployee() {
        return idEmployee;
    }
    public void setIdEmployee(int idEmployee) {
        this.idEmployee = idEmployee;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public List<Task> getTasks() {
        return tasks;
    }
    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void addTask(Task task) {
        this.tasks.add(task);
    }

    public void assignTaskToEmployee(Task task) {
        this.tasks.add(task);
    }

    public int hashCode(){
        return Objects.hash(idEmployee, name);
    }

    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj==null || getClass()!=obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return idEmployee == employee.idEmployee && Objects.equals(name, employee.name);
    }
}
