package BusinessLogic;
import DataModel.*;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        TaskManagement taskManagement = new TaskManagement();

        Employee emp1 = new Employee(1, "Alice");
        Employee emp2 = new Employee(2, "Bob");

        Task task1 = new SimpleTask(101,"Uncompleted", 14,10);
        Task task2 = new SimpleTask(102,"Uncompleted", 15,10);
        Task task3 = new SimpleTask(106,"Uncompleted", 15,8);
        Task task4 = new SimpleTask(107,"Uncompleted", 20,8);
        Task task5 = new SimpleTask(108,"Uncompleted", 22,8);
        Task task6 = new SimpleTask(109,"Uncompleted", 23,7);

        ComplexTask complexTask=new ComplexTask(103, "Uncompleted");
        complexTask.addSubTask(new SimpleTask(104,"Uncompleted", 20,17));
        complexTask.addSubTask(new SimpleTask(105,"Uncompleted", 22,19));

        taskManagement.assignTaskToEmployee(emp2.getIdEmployee(), task1);
        taskManagement.assignTaskToEmployee(emp1.getIdEmployee(), task2);
        taskManagement.assignTaskToEmployee(emp1.getIdEmployee(), task3);
        taskManagement.assignTaskToEmployee(emp1.getIdEmployee(), task4);
        taskManagement.assignTaskToEmployee(emp1.getIdEmployee(), task5);
        taskManagement.assignTaskToEmployee(emp1.getIdEmployee(), task6);
        taskManagement.assignTaskToEmployee(emp1.getIdEmployee(), complexTask);

        System.out.println("Durata totala a muncii pt Alice: " +
                taskManagement.calculateEmployeeWorkDuration(emp1.getIdEmployee()));
        System.out.println("Durata totala a muncii pt Bob: " +
                taskManagement.calculateEmployeeWorkDuration(emp2.getIdEmployee()));

        taskManagement.modifyTaskStatus(emp1.getIdEmployee(),101);
        taskManagement.modifyTaskStatus(emp2.getIdEmployee(),103);

        System.out.println("Sarcinile lui Alice dupa actualizare: ");
        for(Task t: taskManagement.getTaskList(emp1.getIdEmployee())){
            System.out.println("Id: " + t.getIdTask() + ", Status: " + t.getStatusTask());
        }

        Map<Integer, Employee> employees = new HashMap<Integer, Employee>();
        employees.put(emp1.getIdEmployee(), emp1);
        employees.put(emp2.getIdEmployee(), emp2);

        System.out.println("Angajatii care lucreaza peste 40 de ore: ");
        Utility.FilterSortEmployees(taskManagement, employees);

        System.out.println("Statistici sarcini: ");
        System.out.println(Utility.getTaskStatistics(taskManagement));
    }
}