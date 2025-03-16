package DataModel;
import java.io.IOException;
import java.io.Serializable;

final public class SimpleTask extends Task implements Serializable {
    private static final long serialVersionUID = 1L;

    private int endHour;
    private int startHour;

    public SimpleTask(int idTask, String statusTask,int endHour, int startHour) {
        super(idTask, statusTask);
        if(startHour >= endHour){
            throw new IllegalArgumentException("Start hour must be smaller than end hour!");
        }
        this.endHour = endHour;
        this.startHour = startHour;
    }

    public int getEndHour() {
        return endHour;
    }
    public void setEndHour(int endHour) {
        this.endHour = endHour;
    }
    public int getStartHour() {
        return startHour;
    }
    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    @Override
    public int estimateDuration() {
        return endHour - startHour;
    }
}
