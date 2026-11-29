
import javax.swing.*;//import java swing library to create GUI
import javax.swing.table.DefaultTableModel;//DefaultTableClass to manage data displayed inside our JTable
import java.awt.*;//Abstract Toolkit Window to design application interface

public class DeveloperProductivityAnalyzer extends JFrame {

    JTextField taskField, projectField, hoursField;//to accept task name,project name,coding hours
    JTable table;//display all entered tasks in rows and columns
    DefaultTableModel model;//manage table data
    JLabel summary;//display message at bottom

    DeveloperProductivityAnalyzer() {//Constructor
        //window settings
        setTitle("Developer Productivity Analyzer");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        

        //color selection

        Color blue = new Color(25, 65, 120);
        Color yellow = new Color(255, 210, 65);


        //main panel

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(Color.WHITE);
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //application heading 

        JLabel heading = new JLabel("Developer Productivity Analyzer");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(blue);
        main.add(heading, BorderLayout.NORTH);

        // Input fields
        JPanel input = new JPanel(new GridLayout(2, 3, 10, 10));
        input.setBackground(Color.WHITE);

        // empty text fields

        taskField = new JTextField();
        projectField = new JTextField();
        hoursField = new JTextField();


        // label for each input fields

        input.add(new JLabel("Task Name"));
        input.add(new JLabel("Project Name"));
        input.add(new JLabel("Coding Hours"));

        input.add(taskField);
        input.add(projectField);
        input.add(hoursField);

        // Table creation
        model = new DefaultTableModel(
            new String[]{"Task", "Project", "Hours"}, 0
        );//table model with 3 headings

        table = new JTable(model);
        table.setRowHeight(25);

        // Buttons creation
        JButton add = new JButton("Add Task");
        JButton delete = new JButton("Delete Task");
        JButton report = new JButton("View Report");

        //set colors of buttons
        add.setBackground(yellow);
        delete.setBackground(yellow);
        report.setBackground(yellow);

        //set text color to blue

        add.setForeground(blue);
        delete.setForeground(blue);
        report.setForeground(blue);

        //event handling
        add.addActionListener(e -> {
            String task = taskField.getText();
            String project = projectField.getText();
            String hours = hoursField.getText();

            try {
                double h = Double.parseDouble(hours);

                if (task.isEmpty() || project.isEmpty() || h <= 0) {
                    JOptionPane.showMessageDialog(this, "Enter valid details!");
                    return;
                }


                //insert new row into our table
                boolean exists = false;

for (int i = 0; i < model.getRowCount(); i++) {
    if (model.getValueAt(i, 0).toString().equalsIgnoreCase(task)
        && model.getValueAt(i, 1).toString().equalsIgnoreCase(project)) {
        exists = true;
        break;
    }
}

if (exists) {
    JOptionPane.showMessageDialog(null, "Task already exists!");
    return;
}

                model.addRow(new Object[]{task, project, h});

                //clear all text fields
                taskField.setText("");
                projectField.setText("");
                hoursField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid coding hours!");
            }
        });

        //delete task  button
        delete.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row >= 0) {
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task first!");
            }
        });

        //view report button
        report.addActionListener(e -> {
            double total = 0;

            for (int i = 0; i < model.getRowCount(); i++) {
                total += Double.parseDouble(model.getValueAt(i, 2).toString());
            }

            JOptionPane.showMessageDialog(this,
                "Total Tasks: " + model.getRowCount() +
                "\nTotal Coding Hours: " + total);
        });

        //button panel
        JPanel buttons = new JPanel();
        buttons.setBackground(blue);
        buttons.add(add);
        buttons.add(delete);
        buttons.add(report);

        //summary label
        summary = new JLabel("Manage your tasks and track your coding hours");
        summary.setForeground(Color.WHITE);

        //bottom panel
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(blue);
        bottom.add(buttons, BorderLayout.CENTER);
        bottom.add(summary, BorderLayout.SOUTH);

        //center panel
        JPanel center = new JPanel(new BorderLayout(10, 15));
        center.setBackground(Color.WHITE);
        center.add(input, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);

        //combining all panels
        main.add(center, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        //add center and bottom panel to main panel
        add(main);
        setVisible(true);//add main panel to JFrame Window
    }

    public static void main(String[] args) {
        new DeveloperProductivityAnalyzer();
    }//main method
}
