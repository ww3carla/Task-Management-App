package GraphicalUserInterface;

import BusinessLogic.TaskManagement;
import BusinessLogic.Utility;
import DataAccess.Persistence;
import DataModel.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class View extends JFrame {
    private JTextField employeeIdTextField, employeeNameTextField;
    private JTextField taskIdTextField, taskStatusTextField, startHourTextField, endHourTextField, modifyTaskIdTextField, modifyTaskStatusTextField;
    private JComboBox<String> taskTypeComboBox;
    private JComboBox<String> employeeSelectionComboBox;
    private JComboBox<String> taskSelectionComboBox;
    private JButton addEmployeeButton, addTaskButton, resetButton, modifyTaskStatusButton, assignTaskButton;
    private JTable dataTable, employeeTable, taskTable;
    private DefaultTableModel tableModel, employeeTableModel, taskTableModel;
    private Controller controller;

    public View() {
        setTitle("Task Manager APP");
        setSize(1000,800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(255, 234, 206));

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.setBackground(new Color(255, 234, 206));
        inputPanel.setBorder(BorderFactory.createLineBorder(new Color(204, 153, 102)));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5,5,5,5);
        c.fill=GridBagConstraints.HORIZONTAL;

        c.gridx = 0;
        c.gridy = 0;
        inputPanel.add(new JLabel("Employee ID:"),c);
        c.gridx = 1;
        employeeIdTextField = new JTextField(10);
        employeeIdTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(employeeIdTextField, c);

        c.gridx = 0;
        c.gridy = 1;
        inputPanel.add(new JLabel("Employee Name:"),c);
        c.gridx = 1;
        employeeNameTextField = new JTextField(10);
        employeeNameTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(employeeNameTextField,c );

        c.gridx=0;
        c.gridy=2;
        addEmployeeButton = (new JButton("Add Employee"));
        addEmployeeButton.setBackground(new Color(171, 147, 117));
        addEmployeeButton.setForeground(Color.BLACK);
        inputPanel.add(addEmployeeButton, c);

        c.gridx = 0;
        c.gridy = 3;
        inputPanel.add(new JLabel("Task ID:"), c);
        c.gridx = 1;
        taskIdTextField = new JTextField(10);
        taskIdTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(taskIdTextField, c);

        c.gridx = 0;
        c.gridy = 4;
        inputPanel.add(new JLabel("Task Status:"), c);
        c.gridx = 1;
        taskStatusTextField = new JTextField(10);
        taskStatusTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(taskStatusTextField, c);

        c.gridx = 0;
        c.gridy = 5;
        inputPanel.add(new JLabel("Task Type:"), c);
        c.gridx = 1;
        taskTypeComboBox = new JComboBox<>(new String[]{"Simple", "Complex"});
        taskTypeComboBox.setBackground(new Color(255, 253, 234));
        inputPanel.add(taskTypeComboBox, c);

        c.gridx = 0;
        c.gridy = 6;
        inputPanel.add(new JLabel("Start Hour:"), c);
        c.gridx = 1;
        startHourTextField = new JTextField(10);
        startHourTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(startHourTextField, c);

        c.gridx = 0;
        c.gridy = 7;
        inputPanel.add(new JLabel("End Hour:"), c);
        c.gridx = 1;
        endHourTextField = new JTextField(10);
        endHourTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(endHourTextField, c);

        c.gridx=0;
        c.gridy=8;
        addTaskButton = new JButton("Add Task");
        addTaskButton.setBackground(new Color(171, 147, 117));
        addTaskButton.setForeground(Color.BLACK);
        inputPanel.add(addTaskButton, c);

        c.gridx=0;
        c.gridy=9;
        inputPanel.add(new JLabel("Select Employee to Assign Task:"),c);
        c.gridx=1;
        employeeSelectionComboBox = new JComboBox<>();
        employeeSelectionComboBox.setBackground(new Color(255, 253, 234));
        inputPanel.add(employeeSelectionComboBox,c);

        c.gridx=0;
        c.gridy=10;
        inputPanel.add(new JLabel("Select Task to be Assigned:"), c);
        c.gridx=1;
        taskSelectionComboBox = new JComboBox<>();
        taskSelectionComboBox.setBackground(new Color(255, 253, 234));
        inputPanel.add(taskSelectionComboBox, c);

        c.gridx=0;
        c.gridy=11;
        assignTaskButton = new JButton("Assign Task");
        assignTaskButton.setBackground(new Color(171, 147, 117));
        assignTaskButton.setForeground(Color.BLACK);
        inputPanel.add(assignTaskButton, c);

        c.gridx=0;
        c.gridy=12;
        inputPanel.add(new JLabel("Modify Task's Status ID:"),c);
        c.gridx=1;
        modifyTaskIdTextField = new JTextField(10);
        modifyTaskIdTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(modifyTaskIdTextField, c);

        c.gridx=0;
        c.gridy=13;
        inputPanel.add(new JLabel("New Task Status: "),c);
        c.gridx=1;
        modifyTaskStatusTextField = new JTextField(10);
        modifyTaskStatusTextField.setBackground(new Color(255, 253, 234));
        inputPanel.add(modifyTaskStatusTextField, c);

        c.gridx=0;
        c.gridy=14;
        modifyTaskStatusButton = new JButton("Modify Task Status");
        modifyTaskStatusButton.setBackground(new Color(171, 147, 117));
        modifyTaskStatusButton.setForeground(Color.BLACK);
        inputPanel.add(modifyTaskStatusButton, c);

        c.gridx=1;
        c.gridy=14;
        resetButton = new JButton("Reset");
        resetButton.setBackground(new Color(171, 147, 117));
        resetButton.setForeground(Color.BLACK);
        inputPanel.add(resetButton, c);

        add(inputPanel, BorderLayout.NORTH);

        //pt tabele
        JPanel tablesPanel = new JPanel();
        tablesPanel.setLayout(new GridLayout(1,3,10,10));
        //employee
        employeeTableModel = new DefaultTableModel(new String[]{"Employee ID", "Name", "Completed Tasks", "Uncompleted Tasks", "Work Duration"}, 0);
        employeeTable = new JTable(employeeTableModel);
        JScrollPane employeeTableScrollPane = new JScrollPane(employeeTable);
        employeeTable.setFillsViewportHeight(true);
        JPanel employeeTablePanel = new JPanel();
        employeeTablePanel.setLayout(new BorderLayout());
        employeeTablePanel.setBorder(BorderFactory.createTitledBorder("Employees"));
        employeeTablePanel.add(employeeTableScrollPane, BorderLayout.CENTER);

        //task
        taskTableModel = new DefaultTableModel(new String[]{"Task ID", "Task Status", "Task Type", "Start Hour", "End Hour"}, 0);
        taskTable = new JTable(taskTableModel);
        JScrollPane taskTableScrollPane = new JScrollPane(taskTable);
        taskTable.setFillsViewportHeight(true);
        JPanel taskTablePanel = new JPanel();
        taskTablePanel.setLayout(new BorderLayout());
        taskTablePanel.setBorder(BorderFactory.createTitledBorder("Tasks"));
        taskTablePanel.add(taskTableScrollPane, BorderLayout.CENTER);

        JPanel assignPanel = new JPanel();
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Task ID", "Status", "Type", "Duration"},0);
        dataTable = new JTable(tableModel);
        JScrollPane dataTableScrollPane = new JScrollPane(dataTable);
        dataTable.setFillsViewportHeight(true);
        assignPanel.setLayout(new BorderLayout());
        assignPanel.setBorder(BorderFactory.createTitledBorder("Assigned Tasks"));
        assignPanel.add(dataTableScrollPane, BorderLayout.CENTER);

        tablesPanel.add(employeeTablePanel);
        tablesPanel.add(taskTablePanel);
        tablesPanel.add(assignPanel);

        add(tablesPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void setController(Controller controller) {
        this.controller = controller;
        addEmployeeButton.addActionListener(controller);
        addTaskButton.addActionListener(controller);
        resetButton.addActionListener(controller);
        modifyTaskStatusButton.addActionListener(controller);
        assignTaskButton.addActionListener(controller);
        System.out.println("Controller set for view.");
    }

    public void updateEmployeeSelection(List<Employee> emp){
        employeeSelectionComboBox.removeAllItems();
        for(Employee employee : emp){
            employeeSelectionComboBox.addItem(employee.getIdEmployee() + "-" + employee.getName());
        }
    }

    public void updateTaskSelection(List<Task> task) {
        taskSelectionComboBox.removeAllItems();
        for(Task t: task){
            taskSelectionComboBox.addItem(t.getIdTask() + "-" + t.getStatusTask());
        }
    }

    public void updateEmployeeTable1(List<Employee> employeeList){
        DefaultTableModel model=(DefaultTableModel) employeeTable.getModel();
        model.setRowCount(0);

        for(Employee employee : employeeList){
            int completed=0, uncompleted=0, totalDuration=0;

            for(Task t: employee.getTasks()){
                totalDuration+=t.estimateDuration();
                if("Completed".equalsIgnoreCase(t.getStatusTask())){
                    completed++;
                }else{
                    uncompleted++;
                }
            }

            model.addRow(new Object[]{
                    employee.getIdEmployee(),
                    employee.getName(),
                    completed,
                    uncompleted,
                    totalDuration,
            });
        }
    }

    public void updateEmployeeTable(List<Employee> emp){
        DefaultTableModel model = (DefaultTableModel)employeeTable.getModel();
        employeeTableModel.setRowCount(0);

        for(Employee employee : emp) {
            employeeTableModel.addRow(new Object[]{employee.getIdEmployee(), employee.getName()});
        }
    }

    public void updateTaskTable(List<Task> task){
        taskTableModel.setRowCount(0);
        for(Task t: task){
            if(t instanceof SimpleTask){
                SimpleTask simpleTask = (SimpleTask) t;
                taskTableModel.addRow(new Object[]{simpleTask.getIdTask(), simpleTask.getStatusTask(), "Simple",
                                      simpleTask.getStartHour(), simpleTask.getEndHour()});
            }else if(t instanceof ComplexTask){
                ComplexTask complexTask = (ComplexTask) t;
                taskTableModel.addRow(new Object[]{complexTask.getIdTask(), complexTask.getStatusTask(), "Complex"});
            }
        }
    }

    public void updateTaskAssignmentTable(List<Employee> emp){
        tableModel.setRowCount(0);
        for(Employee employee : emp){
            if(employee.getTasks()!=null && !employee.getTasks().isEmpty()){
                for(Task task : employee.getTasks()){
                    tableModel.addRow(new Object[]{employee.getIdEmployee(), employee.getName(),
                            task.getIdTask(), task.getStatusTask(), task.getClass().getSimpleName(), task.estimateDuration()});
                }
            }
        }
    }

    public void resetFields(){
        employeeIdTextField.setText("");
        employeeNameTextField.setText("");
        taskIdTextField.setText("");
        taskStatusTextField.setText("");
        taskTypeComboBox.setSelectedIndex(0);
        startHourTextField.setText("");
        endHourTextField.setText("");
        employeeSelectionComboBox.setSelectedIndex(-1);
        modifyTaskIdTextField.setText("");
        modifyTaskStatusTextField.setText("");
    }

    public JButton getResetButton() {return resetButton;}
    public JButton getAddEmployeeButton() {return addEmployeeButton;}
    public JButton getAddTaskButton() {return addTaskButton;}
    public JButton getModifyTaskStatusButton() {return modifyTaskStatusButton;}
    public JButton getAssignTaskButton() {return assignTaskButton;}
    public JTextField getEmployeeIdTextField() { return employeeIdTextField; }
    public JTextField getEmployeeNameTextField() { return employeeNameTextField; }
    public JTextField getTaskIdTextField() { return taskIdTextField; }
    public JTextField getTaskStatusTextField() { return taskStatusTextField; }
    public JTextField getStartHourTextField() { return startHourTextField; }
    public JTextField getEndHourTextField() { return endHourTextField; }
    public JTextField getModifyTaskIdTextField() { return modifyTaskIdTextField; }
    public JTextField getModifyTaskStatusTextField() { return modifyTaskStatusTextField; }
    public JComboBox<String> getTaskTypeComboBox() { return taskTypeComboBox; }
    public JComboBox<String> getEmployeeSelectionComboBox() { return employeeSelectionComboBox; }
    public JComboBox<String> getTaskSelectionComboBox() { return taskSelectionComboBox; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public DefaultTableModel getEmployeeTableModel() { return employeeTableModel; }
    public DefaultTableModel getTaskTableModel() { return taskTableModel; }
}
