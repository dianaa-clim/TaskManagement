package businessLogic;

import dataModel.ComplexTask;
import dataModel.Employee;
import dataModel.Task;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManagement implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<Employee, List<Task>> map;

    public TaskManagement() {
        map = new HashMap<>();
    }

    public void assignTask(Employee employee, Task task) {
        if(!map.containsKey(employee)) {
            map.put(employee, new ArrayList<>());
        }
        map.get(employee).add(task);
    }

    public int calculateEmployeeWorkDuration(int idEmployee){
        Employee employee = null;
        for(Employee findEmployee: map.keySet() ) {
            if(findEmployee.getIdEmployee() == idEmployee)
                employee = findEmployee;
        }
        if(employee == null){
            System.out.println("Employee not found");
            return 0;
        }
        int duration = 0;
        for(Task task : map.get(employee)) {
            if(task instanceof ComplexTask){
                for(Task subtask: ((ComplexTask) task).getTasks()){
                    if(subtask.getStatusTask().equalsIgnoreCase("completed"))
                        duration += subtask.estimateDuration();
                }
            }
            else {
                if(task.getStatusTask().equalsIgnoreCase("completed"))
                    duration += task.estimateDuration();
            }
        }
        return duration;
    }

    public void modifyTaskStatus(int idEmployee, int idTask){
        Employee employee = null;
        for(Employee findEmployee: map.keySet() ) {
            if(findEmployee.getIdEmployee() == idEmployee)
                employee = findEmployee;
        }
        if(employee == null){
            System.out.println("Employee not found");
            return;
        }
        if(!map.containsKey(employee)) {
            System.out.println("Employee not found");
        }
        for(Task task : map.get(employee)) {
            if (task instanceof ComplexTask) {
                for (Task subtask : ((ComplexTask) task).getTasks()) {
                    if (subtask.getIdTask() == idTask) {
                        if (subtask.getStatusTask().equalsIgnoreCase("completed"))
                            subtask.setStatusTask("uncompleted");
                        else
                            subtask.setStatusTask("completed");
                        System.out.println("Employee " + employee.getIdEmployee() + " status has changed in " + subtask.getStatusTask());
                    }
                }
            } else {
                if (task.getIdTask() == idTask) {
                    if (task.getStatusTask().equalsIgnoreCase("completed"))
                        task.setStatusTask("uncompleted");
                      else
                        task.setStatusTask("completed");
                    System.out.println("Employee id-" + employee.getIdEmployee() + " status has changed in " + task.getStatusTask());
                }
            }
        }
    }

    public  Map<Employee, List<Task>> getMap() {
        return map;
    }
}
