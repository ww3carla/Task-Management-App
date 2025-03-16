package DataAccess;

import java.io.*;
import java.util.*;
import DataModel.*;

public class Persistence {
    public static void saveTasks(List<Task> tasks, String fileName) {
        try(ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(fileName))){
            o.writeObject(tasks);
            System.out.println("Saved Task");
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static List<Task> loadTasks(String fileName) {
        try(ObjectInputStream o = new ObjectInputStream(new FileInputStream(fileName))){
            return (List<Task>) o.readObject();
        }catch(IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
        return null;
    }

    public static void saveEmployees(List<Employee> employees, String fileName) {
        try(ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(fileName))){
            o.writeObject(employees);
            System.out.println("Saved Employee");
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static List<Employee> loadEmployees(String fileName) {
        try(ObjectInputStream o = new ObjectInputStream(new FileInputStream(fileName))){
            return (List<Employee>) o.readObject();
        }catch(IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
        return null;
    }
}
