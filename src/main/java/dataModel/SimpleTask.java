package dataModel;

import java.io.Serializable;

import static java.lang.Math.abs;

public non-sealed class SimpleTask extends Task implements Serializable{
    private static final long serialVersionUID = 1L;
    private int startHour;
    private int endHour;

    public SimpleTask(int idTask, String statusTask, int startHour, int endHour) {
        super(idTask, statusTask);
        this.startHour = startHour;
        this.endHour = endHour;
    }
    public int getStartHour() {
        return startHour;
    }
    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }
    public int getEndHour() {
        return endHour;
    }
    public void setEndHour(int endHour) {
        this.endHour = endHour;
    }

    @Override
    public int estimateDuration() {
            return abs(endHour - startHour);
    }

    public String toString() {
        return super.toString() + "\nStart: " + startHour + ", end: " + endHour + ";\n";
    }
}
