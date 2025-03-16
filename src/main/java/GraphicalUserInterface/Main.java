package GraphicalUserInterface;

import javax.swing.*;

import BusinessLogic.TaskManagement;
import DataAccess.Persistence;
import DataModel.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            View view = new View();
            TaskManagement taskManagement = new TaskManagement();
            List<Employee> emp = new ArrayList<>();
            Map<Integer, Employee> employees = new HashMap<>();
            List<Task> tasks = new ArrayList<>();
            Controller controller = new Controller(view, taskManagement, employees, tasks, emp);
            view.setController(controller);
            view.setVisible(true);
        });
    }
}
