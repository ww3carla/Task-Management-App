package BusinessLogic;
import DataModel.*;
import java.util.*;

public class Utility {

    public static void FilterSortEmployees(TaskManagement taskManagement, Map<Integer, Employee> employees) {
        List<Integer> filtered = new ArrayList<>();

        for(Integer idEmployee: taskManagement.getEmployeeID()){
            int workTime = taskManagement.calculateEmployeeWorkDuration(idEmployee);
            if(workTime>40){
                filtered.add(idEmployee);
            }
        }

        filtered.sort(Comparator.comparingInt(taskManagement::calculateEmployeeWorkDuration));

        for(Integer idEmployee: filtered){
            Employee emp=employees.get(idEmployee);
            if (emp!=null){
                System.out.println(emp.getName());
            }
        }
    }

    public static Map<Integer, Map<String, Integer>> getTaskStatistics(TaskManagement taskManagement) {
        Map<Integer, Map<String, Integer>> statistics = new HashMap<>();

        for(Integer idEmployee: taskManagement.getEmployeeID()){
            List<Task> tasks = taskManagement.getTaskList(idEmployee);

            Map<String, Integer> taskCnt = new HashMap<>();
            taskCnt.put("Completed",0);
            taskCnt.put("Uncompleted",0);

            for(Task task: tasks){
                taskCnt.put(task.getStatusTask(), taskCnt.get(task.getStatusTask())+1);
            }
            statistics.put(idEmployee, taskCnt);
        }
        return statistics;
    }
}
