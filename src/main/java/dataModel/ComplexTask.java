package dataModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public non-sealed class ComplexTask extends Task implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Task> tasks;

    public ComplexTask(int id, String status) {
        super(id, status);
        tasks = new ArrayList<>();
    }
    public List<Task> getTasks() {
        return tasks;
    }
    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
    

    public int estimateDuration(){
        int duration = 0;
        for (Task task : tasks) {
            duration += task.estimateDuration();
        }
        return duration;
    }

    public void addTask(Task task){
        tasks.add(task);
        System.out.println("Taskul " + task.getIdTask() + " a fost adaugat la taskul " + this.getIdTask());
    }

    public void deleteTask(Task task){
        tasks.remove(task);
        System.out.println("Taskul " + task.getIdTask() + " a fost sters din taskul " + this.getIdTask());
    }

    public String toString() {
        return super.toString() + " \ncontine subtaskurile: " + tasks;
    }
}
