package businessLogic;

import dataModel.ComplexTask;
import dataModel.Employee;
import dataModel.Task;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.*;

public class Utility implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map <Employee, List<Task>> employeesTasks;
    private TaskManagement taskManagement;
    private List<Employee> sorted;
    private int completed;
    private int uncompleted;
    private Map<Employee, int[]> numberOfTasks;


    public Utility(TaskManagement taskManagement) {
        this.employeesTasks = taskManagement.getMap();
        this.taskManagement = taskManagement;
        sorted = new ArrayList<>();
        completed = 0;
        uncompleted = 0;
        numberOfTasks = new HashMap<>();
    }

    public void sortOverworkedEmployees() {
        sorted.clear();
        ArrayList<Employee> sortedEmployees = new ArrayList<>();
        for (Employee employee : employeesTasks.keySet()) {
            int duration = taskManagement.calculateEmployeeWorkDuration(employee.getIdEmployee());
            if (duration > 40)
                sortedEmployees.add(employee);
        }
        sortedEmployees.sort(new Comparator<Employee>() {
            public int compare(Employee employee1, Employee employee2) {
                return Integer.compare(taskManagement.calculateEmployeeWorkDuration(employee1.getIdEmployee()),
                        taskManagement.calculateEmployeeWorkDuration(employee2.getIdEmployee()) );
            }
        });
        if (sortedEmployees.isEmpty()) {
            System.out.println("No employees have worked more than 40 hours.");
            return;
        }
        System.out.println("Sorted employees who worked more than 40 hours are: ");
        for(Employee employee : sortedEmployees) {
            System.out.print(employee.getName() + " ");
            if(!sorted.contains(employee))
                sorted.add(employee);
        }
    }

    public void totalTasks(){
        numberOfTasks.clear();
        Map<String, Map<String, Integer>> tasksMap = new HashMap<>();
        for(Employee employee : employeesTasks.keySet()){
            completed = 0;
            uncompleted = 0;
            for(Task task : employeesTasks.get(employee)){
                if (task instanceof ComplexTask){
                    for(Task subtask: ((ComplexTask) task).getTasks()){
                        if(subtask.getStatusTask().equalsIgnoreCase("completed"))
                            completed++;
                        else
                            uncompleted++;
                    }
                }
                else {
                    if (task.getStatusTask().equalsIgnoreCase("completed"))
                        completed++;
                    else
                        uncompleted++;
                }
                numberOfTasks.put(employee, new int[]{completed, uncompleted});
            }
            Map<String, Integer> map = new HashMap<>();
            map.put("completed", completed);
            map.put("uncompleted", uncompleted);
            tasksMap.put(employee.getName(), map);
            System.out.println(employee.getName() + " completed: " + completed + " uncompleted: " + uncompleted);
        }
    }
    public List<Employee> getSortedList(){
        return sorted;
    }
    public int getCompleted(){
        return completed;
    }
    public int getUncompleted(){
        return uncompleted;
    }
    public Map<Employee, int[]> getNumberOfTasks(){
        return numberOfTasks;
    }
}
