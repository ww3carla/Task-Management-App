package DataModel;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

final public class ComplexTask extends Task implements Serializable{
    private static final long serialVersionUID = 1L;

    private List<Task> other = new ArrayList<>();

    public ComplexTask(int idTask, String status) {
        super(idTask, status);
    }

    public void addSubTask(Task t) {
        other.add(t);
    }

    @Override
    public int estimateDuration() {
        int totalDuration = 0;
        for(Task t : other){
            totalDuration += t.estimateDuration();
        }
        return totalDuration;
    }
}
