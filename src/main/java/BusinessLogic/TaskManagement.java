package BusinessLogic;

import DataModel.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;

public class TaskManagement {
    private Map<Integer, List<Task>> map = new HashMap<>();

    public void assignTaskToEmployee(int idEmployee, Task task) {
        List<Task> tasks = map.get(idEmployee);
        if (tasks == null) {
            tasks = new ArrayList<>();
            map.put(idEmployee,tasks);
        }
        tasks.add(task);
    }

    public int calculateEmployeeWorkDuration(int idEmployee) {
        List<Task> tasks = map.get(idEmployee);
        if (tasks == null) {
            return 0;
        }
        int totalDuration = 0;

        for (Task task : tasks) {
            totalDuration+=task.estimateDuration();
        }
        return totalDuration;
    }

    public void modifyTaskStatus(int idEmployee, int idTask) {
        List<Task> tasks = map.get(idEmployee);
        if (tasks == null) {
            return;
        }
        for (Task task : tasks) {
             if(task.getIdTask()==idTask && "Uncompleted".equals(task.getStatusTask())){
                task.setStatusTask("Completed");
                return;
            }
        }
    }

    public List<Task> getTaskList(int idEmployee) {
        return map.get(idEmployee);
    }

    public Set<Integer> getEmployeeID(){
        return map.keySet();
    }
}