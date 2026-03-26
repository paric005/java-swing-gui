import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        // Frame
        JFrame frame = new JFrame("Library Management System");
        frame.setSize(700, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title
        JLabel title = new JLabel("Library Management System");
        title.setBounds(220, 10, 300, 30);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
        frame.add(title);

        // Book Title
        JLabel bookLabel = new JLabel("Book Title:");
        bookLabel.setBounds(30, 60, 100, 25);
        frame.add(bookLabel);

        JTextField bookField = new JTextField();
        bookField.setBounds(120, 60, 150, 25);
        frame.add(bookField);

        // Author
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(300, 60, 100, 25);
        frame.add(authorLabel);

        JTextField authorField = new JTextField();
        authorField.setBounds(360, 60, 150, 25);
        frame.add(authorField);

        // Buttons
        JButton addBtn = new JButton("Add Book");
        addBtn.setBounds(530, 60, 120, 25);
        frame.add(addBtn);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(200, 100, 120, 25);
        frame.add(searchBtn);

        JButton removeBtn = new JButton("Remove Selected");
        removeBtn.setBounds(350, 100, 160, 25);
        frame.add(removeBtn);

        // Table Columns
        String[] columns = {"Book Title", "Author"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 150, 580, 280);
        frame.add(scrollPane);

        // ADD BOOK
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String book = bookField.getText();
                String author = authorField.getText();

                if (book.isEmpty() || author.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter Book Title and Author");
                } else {
                    model.addRow(new Object[]{book, author});
                    bookField.setText("");
                    authorField.setText("");
                }
            }
        });

        // SEARCH BOOK
        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String searchText = bookField.getText().toLowerCase();

                for (int i = 0; i < model.getRowCount(); i++) {

                    String title = model.getValueAt(i, 0).toString().toLowerCase();
                    String author = model.getValueAt(i, 1).toString().toLowerCase();

                    if (title.contains(searchText) || author.contains(searchText)) {
                        table.setRowSelectionInterval(i, i);
                        return;
                    }
                }

                JOptionPane.showMessageDialog(frame, "Book Not Found");
            }
        });

        // REMOVE BOOK
        removeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int selectedRow = table.getSelectedRow();

                if (selectedRow >= 0) {
                    model.removeRow(selectedRow);
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Select a book to remove");
                }
            }
        });

        frame.setVisible(true);
    }
}