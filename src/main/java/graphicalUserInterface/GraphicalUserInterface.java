package graphicalUserInterface;

import businessLogic.TaskManagement;
import businessLogic.Utility;
import dataModel.ComplexTask;
import dataModel.Employee;
import dataModel.SimpleTask;
import dataModel.Task;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GraphicalUserInterface extends JPanel {
    public static void main(String[] args) {
        TaskManagement taskManagement = new TaskManagement();

        Utility utility = new Utility(taskManagement);

        JFrame frame = new JFrame("Task Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);

        JPanel panelMenu = new JPanel();
        JPanel panelComboBoxes = new JPanel();
        JPanel panelDisplay = new JPanel();
        panelMenu.setLayout(new GridLayout(11, 1, 15,10));


        JButton buttonViewEmployees = new JButton("View Employees");
        JButton buttonViewTasks = new JButton("View Tasks");
        JButton buttonAddEmployee = new JButton("Add Employee");
        JButton buttonAddTask = new JButton("Add Task");
        JButton buttonAssignTask = new JButton("Assign task"); //combobox cu employees si tasks
        JButton buttonWorkDuration = new JButton("Work duration"); //combobox cu employees
        JButton buttonModifyStatus = new JButton("Modify task status"); //combobox cu task si employee
        JButton buttonOverworkedEmployees = new JButton("Overworked employees"); //doar afisare
        JButton buttonTotalTasks = new JButton("Total tasks"); //select employee
        JButton serializationButton = new JButton("Save");
        JButton deserializationButton = new JButton("Load");
        JButton[] buttons = {buttonViewEmployees, buttonViewTasks, buttonAddEmployee, buttonAddTask,
        buttonAssignTask, buttonWorkDuration, buttonModifyStatus, buttonOverworkedEmployees,
        buttonTotalTasks, serializationButton, deserializationButton};

        for (JButton button : buttons) {
            panelMenu.add(button);
            button.setBackground(Color.pink);
            button.setFont(new Font("Montserrat", Font.BOLD, 15));
            button.setBorder(BorderFactory.createEtchedBorder(Color.black,Color.black));
        }

        Controller controller = new Controller(panelDisplay,taskManagement,utility);
        buttonViewEmployees.addActionListener(controller);
        buttonViewTasks.addActionListener(controller);
        buttonAddEmployee.addActionListener(controller);
        buttonAddTask.addActionListener(controller);
        buttonAssignTask.addActionListener(controller);
        buttonWorkDuration.addActionListener(controller);
        buttonModifyStatus.addActionListener(controller);
        buttonOverworkedEmployees.addActionListener(controller);
        buttonTotalTasks.addActionListener(controller);
        serializationButton.addActionListener(controller);
        deserializationButton.addActionListener(controller);

        frame.add(panelMenu, BorderLayout.WEST);
        frame.add(panelComboBoxes, BorderLayout.NORTH);
        frame.add(panelDisplay, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}



