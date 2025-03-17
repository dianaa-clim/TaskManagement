package dataAccess;

import businessLogic.TaskManagement;
import businessLogic.Utility;
import dataModel.Employee;
import dataModel.Task;

import java.io.*;
import java.util.List;


public class DataSerialization {
    public static void saveData(String fileName, List<Employee> employees, List<Task> tasks, TaskManagement taskManagement,
                                Utility utility) throws DataAccessException{
        try(FileOutputStream fileOutputStream = new FileOutputStream(fileName)){
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(employees);
            objectOutputStream.writeObject(tasks);
            objectOutputStream.writeObject(taskManagement);
            objectOutputStream.writeObject(utility);
        } catch (IOException ex){
            throw new DataAccessException("Error at saving data!", ex);
        }
    }

    public static Object[] loadData(String fileName) throws DataAccessException{
        try(FileInputStream fileInputStream = new FileInputStream(fileName)){
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            List<Employee> employee = (List<Employee>) objectInputStream.readObject();
            List<Task> task = (List<Task>) objectInputStream.readObject();
            TaskManagement taskManagement = (TaskManagement) objectInputStream.readObject();
            Utility utility = (Utility) objectInputStream.readObject();
            return new Object[]{employee, task, taskManagement, utility};
        } catch (IOException | ClassNotFoundException ex){
            throw new DataAccessException("Error at saving data!", ex);
        }
    }
}
