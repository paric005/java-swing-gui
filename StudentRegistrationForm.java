import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistrationForm {

    public static void main(String[] args) {

        // Frame
        JFrame frame = new JFrame("Student Registration Form");
        frame.setSize(500, 550);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title Label
        JLabel title = new JLabel("Student Registration");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(130, 20, 250, 30);
        frame.add(title);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 100, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 80, 200, 25);
        frame.add(nameField);

        // Roll Number
        JLabel rollLabel = new JLabel("Roll Number:");
        rollLabel.setBounds(50, 120, 100, 25);
        frame.add(rollLabel);

        JTextField rollField = new JTextField();
        rollField.setBounds(150, 120, 200, 25);
        frame.add(rollField);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 160, 100, 25);
        frame.add(genderLabel);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 160, 80, 25);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230, 160, 100, 25);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        frame.add(male);
        frame.add(female);

        // Branch ComboBox
        JLabel branchLabel = new JLabel("Branch:");
        branchLabel.setBounds(50, 200, 100, 25);
        frame.add(branchLabel);

        String branches[] = {"CSE", "ECE", "ME", "CE"};
        JComboBox<String> branchBox = new JComboBox<>(branches);
        branchBox.setBounds(150, 200, 200, 25);
        frame.add(branchBox);

        // Hobbies
        JLabel hobbiesLabel = new JLabel("Hobbies:");
        hobbiesLabel.setBounds(50, 240, 100, 25);
        frame.add(hobbiesLabel);

        JCheckBox reading = new JCheckBox("Reading");
        reading.setBounds(150, 240, 90, 25);

        JCheckBox sports = new JCheckBox("Sports");
        sports.setBounds(240, 240, 90, 25);

        JCheckBox music = new JCheckBox("Music");
        music.setBounds(330, 240, 90, 25);

        frame.add(reading);
        frame.add(sports);
        frame.add(music);

        // Address
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 280, 100, 25);
        frame.add(addressLabel);

        JTextArea addressArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(addressArea);
        scrollPane.setBounds(150, 280, 200, 80);
        frame.add(scrollPane);

        // Submit Button
        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(120, 400, 100, 30);
        frame.add(submitBtn);

        // Reset Button
        JButton resetBtn = new JButton("Reset");
        resetBtn.setBounds(240, 400, 100, 30);
        frame.add(resetBtn);

        // Submit Action
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String roll = rollField.getText();

                String gender = "";
                if (male.isSelected())
                    gender = "Male";
                else if (female.isSelected())
                    gender = "Female";

                String branch = branchBox.getSelectedItem().toString();

                String hobbies = "";
                if (reading.isSelected()) hobbies += "Reading ";
                if (sports.isSelected()) hobbies += "Sports ";
                if (music.isSelected()) hobbies += "Music ";

                String address = addressArea.getText();

                JOptionPane.showMessageDialog(frame,
                        "Name: " + name +
                        "\nRoll: " + roll +
                        "\nGender: " + gender +
                        "\nBranch: " + branch +
                        "\nHobbies: " + hobbies +
                        "\nAddress: " + address);
            }
        });

        // Reset Action
        resetBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                rollField.setText("");
                genderGroup.clearSelection();
                branchBox.setSelectedIndex(0);
                reading.setSelected(false);
                sports.setSelected(false);
                music.setSelected(false);
                addressArea.setText("");
            }
        });

        frame.setVisible(true);
    }
}