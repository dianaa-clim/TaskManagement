package org.example;

import businessLogic.TaskManagement;
import businessLogic.Utility;
import dataModel.ComplexTask;
import dataModel.Employee;
import dataModel.SimpleTask;
import dataModel.Task;

public class Main {
    public static void main(String[] args) {
        Task task1 = new SimpleTask(122,"uncompleted",2,16);
        Task task2 = new SimpleTask(173,"completed",1,16);
        ComplexTask task3 = new ComplexTask(145, "uncompleted");
        Task task4 = new SimpleTask(165, "completed", 9, 18);
        Task task5 = new SimpleTask(165, "completed", 1, 24);
        Task task6 = new SimpleTask(165, "completed", 2, 20);

        System.out.println(task1.toString());
        System.out.println(task2.toString());
        System.out.println(task3.toString());

        task3.addTask(task1);
        task3.addTask(task2);
        System.out.println(task3.toString());

        Employee employee1 = new Employee(3, "Andrei");
        Employee employee2 = new Employee(12, "Alesia");
        TaskManagement taskManagement = new TaskManagement();
        //taskManagement.assignTask(employee1,task1);
        //taskManagement.assignTask(employee1,task2);
        taskManagement.assignTask(employee1,task3);
        taskManagement.assignTask(employee1,task4);
        System.out.println("Employee 3 worked " + taskManagement.calculateEmployeeWorkDuration(3)
                + " hours");

        taskManagement.assignTask(employee2,task4);
        taskManagement.calculateEmployeeWorkDuration(2);
        taskManagement.modifyTaskStatus(employee2.getIdEmployee(),task4.getIdTask());
        System.out.println(task4.toString());

        Utility utility = new Utility(taskManagement);
        utility.totalTasks();
        utility.sortOverworkedEmployees();
    }
}