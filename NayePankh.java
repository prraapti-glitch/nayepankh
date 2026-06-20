import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class NayePankh {

  
    static class Person {
        String name;
        String role;
        int amount;
        String mentor;
        String task;
        String taskStatus;

        public Person(String name, String role, int amount, String mentor, String task) {
            this.name = name;
            this.role = role;
            this.amount = amount;
            this.mentor = mentor;
            this.task = task;
            this.taskStatus = "Pending";
        }
    }

    static ArrayList<Person> personList = new ArrayList<>();

    public static void main(String[] args) {
        // Create the main window
        JFrame frame = new JFrame("NayePankh Foundation - Simple Version");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        JPanel addPanel = new JPanel(new GridLayout(7, 2, 10, 10)); // 7 rows, 2 columns

        JTextField nameInput = new JTextField();
        String[] roleOptions = {"Donor", "Volunteer", "Intern"};
        JComboBox<String> roleInput = new JComboBox<>(roleOptions);
        JTextField amountInput = new JTextField("0"); // Default 0
        JTextField mentorInput = new JTextField("None"); // Default None
        JTextField taskInput = new JTextField("None"); // Default None
        JButton saveButton = new JButton("Save Record");

        addPanel.add(new JLabel(" Full Name:"));
        addPanel.add(nameInput);
        
        addPanel.add(new JLabel(" Select Role:"));
        addPanel.add(roleInput);
        
        addPanel.add(new JLabel(" Amount Donated/Raised (Put 0 if none):"));
        addPanel.add(amountInput);
        
        addPanel.add(new JLabel(" Assign Mentor Name (Put None if donor):"));
        addPanel.add(mentorInput);
        
        addPanel.add(new JLabel(" Assign Task (Put None if donor):"));
        addPanel.add(taskInput);
        
        addPanel.add(new JLabel(""));
        addPanel.add(saveButton);

        JPanel viewPanel = new JPanel(new BorderLayout());

     
        JPanel topPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        
        JTextField searchInput = new JTextField();
        JButton searchButton = new JButton("Search by Name");
        JButton showAllButton = new JButton("Show All");

        JTextField taskDoneInput = new JTextField("Enter Name here...");
        JButton markDoneButton = new JButton("Mark Task as Done");

        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchInput);
        topPanel.add(searchButton);
        topPanel.add(showAllButton);
        topPanel.add(taskDoneInput);
        topPanel.add(markDoneButton);

     
        String[] columns = {"Name", "Role", "Amount", "Mentor", "Task", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);

        viewPanel.add(topPanel, BorderLayout.NORTH);
        viewPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel reportPanel = new JPanel(new BorderLayout());
        JTextArea reportText = new JTextArea();
        JButton generateButton = new JButton("Click to Generate Report");
        
        reportPanel.add(generateButton, BorderLayout.NORTH);
        reportPanel.add(new JScrollPane(reportText), BorderLayout.CENTER);

  
        tabs.addTab("Add Record", addPanel);
        tabs.addTab("View & Tasks", viewPanel);
        tabs.addTab("Reports", reportPanel);
        frame.add(tabs);

      

        saveButton.addActionListener(e -> {
            try {
                String name = nameInput.getText();
                String role = roleInput.getSelectedItem().toString();
                int amount = Integer.parseInt(amountInput.getText());
                String mentor = mentorInput.getText();
                String task = taskInput.getText();

       
                Person p = new Person(name, role, amount, mentor, task);
                personList.add(p);

                JOptionPane.showMessageDialog(frame, "Saved successfully!");
                
                // Clear inputs
                nameInput.setText("");
                amountInput.setText("0");
                mentorInput.setText("None");
                taskInput.setText("None");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: Please enter a valid number for amount.");
            }
        });


        showAllButton.addActionListener(e -> {
            tableModel.setRowCount(0); 
            for (Person p : personList) {
                tableModel.addRow(new Object[]{p.name, p.role, p.amount, p.mentor, p.task, p.taskStatus});
            }
        });


        searchButton.addActionListener(e -> {
            tableModel.setRowCount(0); 
            String searchWord = searchInput.getText().toLowerCase();
            
            for (Person p : personList) {
                if (p.name.toLowerCase().contains(searchWord)) {
                    tableModel.addRow(new Object[]{p.name, p.role, p.amount, p.mentor, p.task, p.taskStatus});
                }
            }
        });

   
        markDoneButton.addActionListener(e -> {
            String nameToUpdate = taskDoneInput.getText();
            boolean found = false;

            for (Person p : personList) {
                if (p.name.equalsIgnoreCase(nameToUpdate)) {
                    p.taskStatus = "Done";
                    found = true;
                }
            }

            if (found) {
                JOptionPane.showMessageDialog(frame, "Task marked as done for " + nameToUpdate);
                showAllButton.doClick(); 
            } else {
                JOptionPane.showMessageDialog(frame, "Person not found!");
            }
        });

   
        generateButton.addActionListener(e -> {
            int totalMoney = 0;
            int totalVolunteers = 0;
            int totalTasksDone = 0;

            for (Person p : personList) {
                totalMoney = totalMoney + p.amount;
                
                if (p.role.equals("Volunteer") || p.role.equals("Intern")) {
                    totalVolunteers++;
                }
                
                if (p.taskStatus.equals("Done")) {
                    totalTasksDone++;
                }
            }

            String report = "=== NAYEPANKH FOUNDATION REPORT ===\n\n";
            report += "Total People Registered: " + personList.size() + "\n";
            report += "Total Money Raised: Rs " + totalMoney + "\n";
            report += "Total Volunteers & Interns: " + totalVolunteers + "\n";
            report += "Total Tasks Completed: " + totalTasksDone + "\n";
            
            reportText.setText(report);
        });

   
        frame.setVisible(true);
    }
}