package graphicalUserInterface;

import businessLogic.TaskManagement;
import businessLogic.Utility;
import dataAccess.DataAccessException;
import dataAccess.DataSerialization;
import dataModel.ComplexTask;
import dataModel.Employee;
import dataModel.SimpleTask;
import dataModel.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.*;
import java.util.List;

public class Controller implements ActionListener {
    private TaskManagement taskManagement;
    private Utility utility;
    private JPanel display;
    private List<Task> tasks;
    private ArrayList<Employee> employees;
    private ComplexTask taskComplex;

    public Controller(JPanel panel, TaskManagement taskManagement, Utility utility) {
        this.taskManagement = taskManagement;
        this.utility = utility;
        this.display = panel;
        tasks = new ArrayList<>();
        employees = new ArrayList<>();
    }

    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();
        if (command.equals("View Employees")) {
            display.removeAll();
            JTextArea text = new JTextArea();
            text.setEditable(false);
            text.setFont(new Font("Montserrat", Font.BOLD, 16));
            text.append("\n");
            for (Employee employee : employees) {
                text.append("    " +  employee.getName() + " (ID: " + employee.getIdEmployee() + ")\n");
            }
            JScrollPane scrollPane = new JScrollPane(text);
            display.add(scrollPane);
            display.setLayout(new BorderLayout());
            display.add(text);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("View Tasks")) {
            display.removeAll();
            JTextArea text = new JTextArea();
            text.setEditable(false);
            text.setFont(new Font("Montserrat", Font.BOLD, 16));
            text.append("\n");
            for(Task task: tasks) {
                text.append("    " + task.getIdTask() + " (" + task.getStatusTask() + ")\n");
                if(task instanceof ComplexTask){
                    for(Task subtask: ((ComplexTask) task).getTasks()){
                        text.append("        - " + subtask.getIdTask() + " (" + subtask.getStatusTask() + ")\n");
                    }
                }
            }
            JScrollPane scrollPane = new JScrollPane(text);
            display.add(scrollPane);
            display.setLayout(new BorderLayout());
            display.add(text);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Add Employee")) {
            display.removeAll();
            JTextField nameField = new JTextField(20);
            JTextField idField = new JTextField(20);

            JButton addButton = new JButton("Add Employee");
            addButton.setBackground(Color.pink);
            addButton.setFont(new Font("Montserrat", Font.BOLD, 15));
            addButton.setBorder(BorderFactory.createEtchedBorder(Color.black,Color.black));

            JPanel panel = new JPanel();
            panel.setLayout(new FlowLayout());

            JLabel label1 = new JLabel("Name:");
            label1.setFont(new Font("Montserrat", Font.BOLD, 16));
            panel.add(label1);
            panel.add(nameField);
            JLabel label2 = new JLabel("ID:");
            label2.setFont(new Font("Montserrat", Font.BOLD, 16));
            panel.add(label2);
            panel.add(idField);
            panel.add(addButton);
            display.add(panel, BorderLayout.CENTER);
            addButton.addActionListener( new ActionListener() {
                public void actionPerformed (ActionEvent e){
                    String name = nameField.getText();
                    String id = idField.getText();
                    int ok =1;
                    for(Employee employee: employees) {
                        if(employee.getIdEmployee() == Integer.parseInt(id)){
                            JOptionPane.showMessageDialog(null, "Employee already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                            ok = 0;
                        }
                    }
                    if(ok == 1){
                        Employee employee = new Employee(Integer.parseInt(id),name);
                        employees.add(employee);
                        nameField.setText("");
                        idField.setText("");
                    }
                }
            });
            display.repaint();
            display.revalidate();
        }

        if (command.equals("Add Task")) {
            display.removeAll();

            JLabel labelType = new JLabel("Select Task Type:");
            labelType.setFont(new Font("Montserrat", Font.BOLD, 16));

            String[] taskTypes = {"SimpleTask", "ComplexTask"};
            JComboBox<String> taskTypeCombo = new JComboBox<>(taskTypes);
            taskTypeCombo.setFont(new Font("Montserrat", Font.BOLD, 16));
            taskTypeCombo.setBackground(Color.pink);

            JTextField idField = new JTextField(10);
            JTextField statusField = new JTextField(10);
            JTextField startHourField = new JTextField(10);
            JTextField endHourField = new JTextField(10);

            JButton addButton = new JButton("Add Task");
            addButton.setBackground(Color.pink);
            addButton.setFont(new Font("Montserrat", Font.BOLD, 16));
            addButton.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.black));

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(6, 2, 5, 5));

            panel.add(labelType);
            panel.add(taskTypeCombo);
            JLabel labelId = new JLabel("ID:");
            labelId.setFont(new Font("Montserrat", Font.BOLD, 16));
            panel.add(labelId);
            panel.add(idField);
            JLabel labelStatus = new JLabel("Status:");
            labelStatus.setFont(new Font("Montserrat", Font.BOLD, 16));
            panel.add(labelStatus);
            panel.add(statusField);
            JLabel labelStartHour = new JLabel("Start hour:");
            labelStartHour.setFont(new Font("Montserrat", Font.BOLD, 16));
            panel.add(labelStartHour);
            panel.add(startHourField);
            JLabel labelEndHour = new JLabel("End hour:");
            labelEndHour.setFont(new Font("Montserrat", Font.BOLD, 16));
            panel.add(endHourField);
            panel.add(addButton);

            startHourField.setEnabled(true);
            endHourField.setEnabled(true);

            taskTypeCombo.addActionListener(e1 -> {
                boolean isSimpleTask = Objects.equals(taskTypeCombo.getSelectedItem(), "SimpleTask");
                startHourField.setEnabled(isSimpleTask);
                endHourField.setEnabled(isSimpleTask);
            });

            addButton.addActionListener(e1 -> {
                try {
                    int id = Integer.parseInt(idField.getText());
                    String status = statusField.getText();
                    String selectedType = (String) taskTypeCombo.getSelectedItem();

                    if ("SimpleTask".equals(selectedType)) {
                        int startHour = Integer.parseInt(startHourField.getText());
                        int endHour = Integer.parseInt(endHourField.getText());
                        tasks.add(new SimpleTask(id, status, startHour, endHour));
                    } else {
                        ComplexTask newComplexTask = new ComplexTask(id, status);
                        tasks.add(newComplexTask);

                        JDialog subtaskDialog = new JDialog();
                        subtaskDialog.setFont(new Font("Montserrat", Font.BOLD, 16));
                        subtaskDialog.setTitle("Select Subtasks");
                        subtaskDialog.setSize(400, 550);
                        subtaskDialog.setLayout(new BorderLayout());

                        DefaultListModel<Task> listModel = new DefaultListModel<>();
                        for (Task task : tasks) {
                            if (task != newComplexTask) {
                                listModel.addElement(task);
                            }
                        }
                        JList<Task> taskList = new JList<>(listModel);
                        taskList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
                        JScrollPane scrollPane = new JScrollPane(taskList);
                        taskList.setFont(new Font("Montserrat", Font.BOLD, 15));
                        taskList.setBackground(Color.pink);

                        JButton confirmButton = new JButton("Add Selected Subtasks");
                        confirmButton.setBackground(Color.pink);
                        confirmButton.setFont(new Font("Montserrat", Font.BOLD, 15));
                        confirmButton.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.black));
                        confirmButton.addActionListener(e2 -> {
                            List<Task> selectedTasks = taskList.getSelectedValuesList();
                            for (Task task : selectedTasks) {
                                newComplexTask.addTask(task);
                            }
                            //subtaskDialog.dispose();
                         });

                        subtaskDialog.add(scrollPane, BorderLayout.CENTER);
                        subtaskDialog.add(confirmButton, BorderLayout.SOUTH);
                        subtaskDialog.setVisible(true);
                    }
                    idField.setText("");
                    statusField.setText("");
                    startHourField.setText("");
                    endHourField.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            display.add(panel);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Assign task")){
            display.removeAll();
            JLabel selectEmployeeLabel = new JLabel("Select Employee:");
            selectEmployeeLabel.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectEmployeeLabel.setBackground(Color.pink);
            JComboBox<Employee> selectEmployee = new JComboBox<>();
            selectEmployee.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectEmployee.setBackground(Color.pink);
            for(Employee employee : employees){
                selectEmployee.addItem(employee);
            }
            JLabel selectTaskLabel = new JLabel("Select Task:");
            selectTaskLabel.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectTaskLabel.setBackground(Color.pink);
            JComboBox<Task> selectTask = new JComboBox<>();
            selectTask.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectTask.setBackground(Color.pink);
            for(Task task : tasks){
                selectTask.addItem(task);
            }
            JButton assignButton = new JButton("Assign Task");
            assignButton.setBackground(Color.pink);
            assignButton.setFont(new Font("Montserrat", Font.BOLD, 16));
            assignButton.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.black));
            JTextArea text = new JTextArea();
            text.setFont(new Font("Montserrat", Font.PLAIN, 16));
            text.setBackground(Color.pink);
            text.setEditable(false);

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(6, 2, 10, 10));
            panel.add(selectEmployeeLabel);
            panel.add(selectEmployee);
            panel.add(selectTaskLabel);
            panel.add(selectTask);
            panel.add(assignButton);
            panel.add(text);

            assignButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Employee employee = (Employee) selectEmployee.getSelectedItem();
                    Task task = (Task) selectTask.getSelectedItem();
                    if(employee != null && task != null){
                        taskManagement.assignTask(employee, task);
                        text.append("Task " + task.getIdTask() + " assign to " + employee.getIdEmployee());
                    }
                }
            });

            display.add(panel);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Work duration")){
            display.removeAll();
            JLabel selectEmployeeLabel = new JLabel("Select Employee:");
            selectEmployeeLabel.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectEmployeeLabel.setBackground(Color.pink);
            JComboBox<Employee> selectEmployee = new JComboBox<>();
            selectEmployee.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectEmployee.setBackground(Color.pink);
            for(Employee employee : employees){
                selectEmployee.addItem(employee);
            }
            JButton calculateButton = new JButton("Calculate");
            calculateButton.setBackground(Color.pink);
            calculateButton.setFont(new Font("Montserrat", Font.BOLD, 16));
            calculateButton.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.black));
            JTextArea text = new JTextArea();
            text.setFont(new Font("Montserrat", Font.BOLD, 15));
            text.setBackground(Color.pink);
            text.setEditable(false);
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(6, 2, 10, 10));
            panel.add(selectEmployeeLabel);
            panel.add(selectEmployee);
            panel.add(calculateButton);
            panel.add(text);
            calculateButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Employee employee = (Employee) selectEmployee.getSelectedItem();
                    int hours = taskManagement.calculateEmployeeWorkDuration(employee.getIdEmployee());
                    text.append("Employee " + employee.getIdEmployee() + " worked " + hours + " hours\n");
                }
            });
            display.add(panel);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Modify task status")){
            display.removeAll();
            JLabel selectEmployeeLabel = new JLabel("Select Employee:");
            selectEmployeeLabel.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectEmployeeLabel.setBackground(Color.pink);
            JComboBox<Employee> selectEmployee = new JComboBox<>();
            selectEmployee.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectEmployee.setBackground(Color.pink);
            for(Employee employee : employees){
                selectEmployee.addItem(employee);
            }
            JLabel selectTaskLabel = new JLabel("Select Task:");
            selectTaskLabel.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectTaskLabel.setBackground(Color.pink);
            JComboBox<Task> selectTask = new JComboBox<>();
            selectTask.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectTask.setBackground(Color.pink);
            for(Task task : tasks){
                selectTask.addItem(task);
            }
            JButton modifyButton = new JButton("Modify task status");
            modifyButton.setBackground(Color.pink);
            modifyButton.setFont(new Font("Montserrat", Font.BOLD, 16));
            modifyButton.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.black));
            JTextArea text = new JTextArea();
            text.setFont(new Font("Montserrat", Font.BOLD, 15));
            text.setBackground(Color.pink);
            text.setEditable(false);
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(6, 2, 10, 10));
            panel.add(selectEmployeeLabel);
            panel.add(selectEmployee);
            panel.add(selectTaskLabel);
            panel.add(selectTask);
            panel.add(modifyButton);
            panel.add(text);

            modifyButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Employee employee = (Employee) selectEmployee.getSelectedItem();
                    Task task = (Task) selectTask.getSelectedItem();
                    if(employee != null && task != null){
                        taskManagement.modifyTaskStatus(employee.getIdEmployee(), task.getIdTask());
                        text.append("Task " + task.getIdTask() + " from employee " + employee.getIdEmployee() + " status has changed.");
                    }
                }
            });
            display.add(panel);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Overworked employees")){
            display.removeAll();
            JButton calculateButton = new JButton("Calculate");
            calculateButton.setBackground(Color.pink);
            calculateButton.setFont(new Font("Montserrat", Font.BOLD, 16));
            calculateButton.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.black));
            JTextArea text = new JTextArea();
            text.setFont(new Font("Montserrat", Font.BOLD, 15));
            text.setBackground(Color.pink);
            text.setEditable(false);
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(6, 2, 10, 10));
            panel.add(calculateButton);
            panel.add(text);

            calculateButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    utility.sortOverworkedEmployees();
                    List<Employee> sortedEmployees = new ArrayList<>();
                    sortedEmployees = utility.getSortedList();
                    for(Employee employee : sortedEmployees){
                        text.append(employee.getIdEmployee() + " worked " + taskManagement.calculateEmployeeWorkDuration(employee.getIdEmployee()) + " hours\n");
                    }
                }
            });

            display.add(panel);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Total tasks")){
            display.removeAll();
            JLabel calculateLabel = new JLabel("Select Employee:");
            calculateLabel.setFont(new Font("Montserrat", Font.BOLD, 16));
            calculateLabel.setBackground(Color.pink);
            JComboBox<Employee> selectEmployee = new JComboBox<>();
            selectEmployee.setFont(new Font("Montserrat", Font.BOLD, 16));
            selectEmployee.setBackground(Color.pink);
            for(Employee employee : employees){
                selectEmployee.addItem(employee);
            }
            JButton calculateButton = new JButton("Calculate");
            calculateButton.setBackground(Color.pink);
            calculateButton.setFont(new Font("Montserrat", Font.BOLD, 16));
            calculateButton.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.black));
            JTextArea text = new JTextArea();
            text.setFont(new Font("Montserrat", Font.BOLD, 15));
            text.setBackground(Color.pink);
            text.setEditable(false);
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(6, 2, 10, 10));
            panel.add(calculateLabel);
            panel.add(selectEmployee);
            panel.add(calculateButton);
            panel.add(text);

            calculateButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    utility.totalTasks();
                    Employee employee = (Employee) selectEmployee.getSelectedItem();
                    Map<Employee, int[]> map = new HashMap<>();
                    map = utility.getNumberOfTasks();
                    int completed = 0;
                    int uncompleted = 0;
                    for(Map.Entry<Employee, int[]> entry : map.entrySet()){
                        if(employee.getIdEmployee() == entry.getKey().getIdEmployee()){
                            String name = employee.getName();
                            int id = employee.getIdEmployee();
                            int[] completedUncompleted = entry.getValue();
                            completed = completedUncompleted[0];
                            uncompleted = completedUncompleted[1];
                            text.append("Employee " + employee.getIdEmployee() + " has " + completed + " completed tasks and " +
                                    uncompleted + " uncompleted tasks\n");
                        }
                    }
                }
            });
            display.add(panel);
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Save")){
            display.removeAll();
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showSaveDialog(display);
            if(option == JFileChooser.APPROVE_OPTION){
                File file = fileChooser.getSelectedFile();
                try{
                    DataSerialization.saveData(file.getAbsolutePath(),employees,tasks,taskManagement,utility);
                    JOptionPane.showMessageDialog(display, "Data saved succesfully!", "Succes",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch(DataAccessException ex){
                    JOptionPane.showMessageDialog(display,"Error at saving data!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
            display.repaint();
            display.revalidate();
        }
        if(command.equals("Load")){
            display.removeAll();
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showOpenDialog(display);
            if(option == JFileChooser.APPROVE_OPTION){
                File file = fileChooser.getSelectedFile();
                try {
                    Object[] loadedData = DataSerialization.loadData(file.getAbsolutePath());
                    employees = (ArrayList<Employee>) loadedData[0];
                    tasks = (ArrayList<Task>) loadedData[1];
                    taskManagement = (TaskManagement) loadedData[2];
                    utility = (Utility) loadedData[3];
                    JOptionPane.showMessageDialog(display,"Data loaded succesfully", "Succes",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch(DataAccessException ex){
                    JOptionPane.showMessageDialog(display,"Error at loading data!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}