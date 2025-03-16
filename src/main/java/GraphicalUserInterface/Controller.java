package GraphicalUserInterface;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.util.*;

import DataAccess.Persistence;
import DataModel.*;
import BusinessLogic.*;
import javafx.css.converter.LadderConverter;
import java.util.*;

public class Controller implements ActionListener {
    private View view;
    private List<Employee> emp= new ArrayList<>();
    Map<Integer, Employee> employees = new HashMap<>();
    TaskManagement taskManagement = new TaskManagement();
    private List<Task> tasks = new ArrayList<>();

    public Controller(View view, TaskManagement taskManagement, Map<Integer, Employee> employees, List<Task> tasks, List<Employee> emp) {
        this.taskManagement = taskManagement;
        this.employees = employees;
        this.tasks = tasks;
        this.emp = emp;
        this.view = view;
        loadSavedData();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Action performed:" + e.getActionCommand());//debug

        if(e.getSource()==view.getTableModel()) return;

        if(e.getActionCommand().equals("Add Employee")){
            addEmployee();
        }else if(e.getActionCommand().equals("Add Task")){
            adddTask();
        }else if(e.getActionCommand().equals("Reset")){
            view.resetFields();
        }else if(e.getActionCommand().equals("Modify Task Status")){
            modifyTaskStatus();
        }else if(e.getActionCommand().equals("Assign Task")){
            assignTaskToEmployee();
        }
    }

    private void addEmployee() {
        try{
            int id=Integer.parseInt(view.getEmployeeIdTextField().getText());
            String name=view.getEmployeeNameTextField().getText();
            Employee e = new Employee(id,name);
            emp.add(e);
            employees.put(id, e);
            saveData();
            view.updateEmployeeSelection(emp);
            view.updateEmployeeTable1(emp);
            System.out.println("Employee added: " + e.getIdEmployee() + "-" + e.getName());
            System.out.println("Total employees: " + emp.size());
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(view, "Invalid Employee ID", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void adddTask() {
        try {
            int taskId = Integer.parseInt(view.getTaskIdTextField().getText());
            String status = view.getTaskStatusTextField().getText();
            String type = (String) view.getTaskTypeComboBox().getSelectedItem();
            Task task;

            if ("Simple".equals(type)) {
                int stHour = Integer.parseInt(view.getStartHourTextField().getText());
                int etHour = Integer.parseInt(view.getEndHourTextField().getText());
                task = new SimpleTask(taskId, status, etHour, stHour);
            } else {
                task = new ComplexTask(taskId, status);

                int stHour = Integer.parseInt(view.getStartHourTextField().getText());
                int etHour = Integer.parseInt(view.getEndHourTextField().getText());
                Task subTask = new SimpleTask(taskId, status, etHour, stHour);
                ((ComplexTask) task).addSubTask(subTask);
            }

            tasks.add(task);
            saveData();

            view.updateTaskTable(tasks);
            view.updateTaskSelection(tasks);
            view.updateEmployeeTable1(emp);
            System.out.println("Task added: " + task.getIdTask());
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(view, "Please enter a valid number", "Error", JOptionPane.ERROR_MESSAGE);
        }

        System.out.println("Task added");
        System.out.println("Total tasks: " + tasks.size());
    }

    private void assignTaskToEmployee() {
        try{

           String selectedEmployee =(String) view.getEmployeeSelectionComboBox().getSelectedItem();
           String selectedTask = (String) view.getTaskSelectionComboBox().getSelectedItem();

           if(selectedEmployee==null || selectedTask==null) {
              JOptionPane.showMessageDialog(view, "Please select an employee", "Error", JOptionPane.ERROR_MESSAGE);
              return;
           }

           int employeeId = Integer.parseInt(selectedEmployee.split("-")[0]);
           int taskId = Integer.parseInt(selectedTask.split("-")[0]);

           Employee e= null; Task task = null;

           for(Employee e1 : emp){
               if(e1.getIdEmployee()==employeeId){
                   e=e1;
                   break;
               }
           }

           for(Task t: tasks){
               if(t.getIdTask()==taskId){
                   task=t;
                   break;
               }
           }

           if(e!=null && task!=null) {
               e.addTask(task);
               taskManagement.assignTaskToEmployee(employeeId,task);
               view.updateTaskAssignmentTable(emp);
               view.updateTaskSelection(tasks);

               view.updateEmployeeTable1(emp);
           }
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(view, "Error with assigning task", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void modifyTaskStatus() {
        try {
            String taskidText = view.getModifyTaskIdTextField().getText();
            if (taskidText == null || taskidText.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Task Id cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int taskId = Integer.parseInt(taskidText);
            String newStat = view.getModifyTaskStatusTextField().getText();
            if (newStat == null || newStat.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter a valid task status", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean ok = false;
            for (Task task : tasks) {
                if (task.getIdTask() == taskId) {
                    task.setStatusTask(newStat);
                    saveData();

                    view.updateTaskTable(tasks);
                    view.updateTaskAssignmentTable(emp);
                    view.updateTaskSelection(tasks);
                    view.updateEmployeeTable1(emp);
                    ok = true;
                    break;
                }
            }

            if (!ok) JOptionPane.showMessageDialog(view, "Task not found", "Error", JOptionPane.ERROR_MESSAGE);
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(view, "Please enter a valid number", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveData() {
        Persistence.saveEmployees(emp, "employees.ser");
        Persistence.saveTasks(tasks, "tasks.ser");
    }

    private void loadSavedData() {
        List<Employee> loadedEmployees = Persistence.loadEmployees("employees.ser");
        List<Task> loadedTasks = Persistence.loadTasks("tasks.ser");

        if(loadedEmployees != null) {
            emp = loadedEmployees;

            for(Employee e: emp){
                if(e.getTasks()==null){
                    e.setTasks(new ArrayList<>());
                }
            }
            System.out.println("Loaded employees: " + emp.size());
        }
        if(loadedTasks != null) {
            tasks = loadedTasks;
        }else{
            tasks = new ArrayList<>();
        }

        view.updateEmployeeSelection(emp);
        view.updateTaskSelection(tasks);
        view.updateEmployeeTable(emp);
        view.updateTaskAssignmentTable(emp);
        view.updateTaskTable(tasks);
        view.updateEmployeeTable1(emp);
    }
}
