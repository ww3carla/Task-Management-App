package Application;

import DataAccess.Persistence;
import DataModel.*;
import BusinessLogic.TaskManagement;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1,"Alice"));
        employees.add(new Employee(2,"Bob"));

        List<Task> tasks = new ArrayList<>();
        tasks.add(new SimpleTask(101,"Uncompleted", 18,10));
        tasks.add(new SimpleTask(102,"Completed", 18,10));
        ComplexTask complexTask = new ComplexTask(103, "Uncompleted");
        complexTask.addSubTask(new SimpleTask(104,"Completed", 18,10));
        tasks.add(complexTask);

        Persistence.saveEmployees(employees, "employees.ser");
        Persistence.saveTasks(tasks, "tasks.ser");

        List<Employee> loadedEmployees = Persistence.loadEmployees("employees.ser");
        List<Task> loadedTasks = Persistence.loadTasks("tasks.ser");

        System.out.println("Employees loaded from file");
        if (loadedEmployees != null) {
            for(Employee e : loadedEmployees) {
                System.out.println("ID: " + e.getIdEmployee() + ", Name: " + e.getName());
            }
        }

        System.out.println("\nTasks loaded from file");
        if (loadedTasks != null) {
            for(Task t : loadedTasks) {
                System.out.println("Task ID: " + t.getIdTask() + ", Status: " + t.getStatusTask()
                + ", Estimated Duration: " + t.estimateDuration());
            }
        }

        TaskManagement taskManagement = new TaskManagement();
        taskManagement.assignTaskToEmployee(1,new SimpleTask(105,"Uncompleted", 18,10));
        taskManagement.assignTaskToEmployee(2,new SimpleTask(106,"Completed", 18,10));
        taskManagement.assignTaskToEmployee(3,new SimpleTask(107,"Completed", 18,10));

        System.out.println("\nEmployee tasks duration");
        for(Employee e : loadedEmployees) {
            int dur = taskManagement.calculateEmployeeWorkDuration(e.getIdEmployee());
            System.out.println("Employee "+e.getName()+" work duration: "+dur);
        }
    }
}
