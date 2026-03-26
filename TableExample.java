import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TableExample {

    public static void main(String[] args) {

        // Create Frame
        JFrame frame = new JFrame("Student Records");

        // Column Names
        String[] columnNames = {"Fname", "Lname", "Age"};

        // Table Data (5 Records)
        Object[][] data = {
                {"Rahul", "Sharma", 21},
                {"Anita", "Das", 22},
                {"Rohit", "Kumar", 20},
                {"Sneha", "Roy", 23},
                {"Amit", "Sen", 24}
        };

        // Create Table Model
        DefaultTableModel model = new DefaultTableModel(data, columnNames);

        // Create JTable
        JTable table = new JTable(model);

        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(table);

        // Add ScrollPane to Frame
        frame.add(scrollPane);

        // Frame Settings
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}