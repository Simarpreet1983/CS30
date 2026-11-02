
package Mastery;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.DefaultComboBoxModel;

public class mastery2 {

    JFrame frame;
    JTextField First_Name;
    JTextField Last_name;
    JComboBox Grade;
    JComboBox School;
    JTextArea outputTextArea;

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    mastery2 window = new mastery2();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public mastery2() {
        initialize();
    }

    private void initialize() {

        frame = new JFrame();
        frame.setBounds(100, 100, 600, 430);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        
        First_Name = new JTextField();
        First_Name.setText("first name");
        First_Name.setBounds(20, 55, 145, 20);
        frame.getContentPane().add(First_Name);

       
        Last_name = new JTextField();
        Last_name.setText("last name");
        Last_name.setBounds(172, 55, 145, 20);
        frame.getContentPane().add(Last_name);

        
        Grade = new JComboBox();
        Grade.setModel(new DefaultComboBoxModel(
            new String[] {"Select Grade:", "Grade 10", "Grade 11", "Grade 12"}
        ));
        Grade.setSelectedIndex(0);
        Grade.setBounds(27, 96, 100, 27);
        frame.getContentPane().add(Grade);

        
        School = new JComboBox();
        School.setModel(new DefaultComboBoxModel(
            new String[] {"Select School:", "Western",
                "Lester B Pearson", "Crescent Heights", "Nelson Mandela"}
        ));
        School.setSelectedIndex(0);
        School.setBounds(178, 101, 145, 22);
        frame.getContentPane().add(School);

        
        JButton Submit = new JButton("Submit");
        Submit.setBounds(350, 78, 88, 150);
        frame.getContentPane().add(Submit);

        
        outputTextArea = new JTextArea();
        outputTextArea.setBounds(20, 151, 297, 56);
        outputTextArea.setForeground(java.awt.Color.BLUE);
        outputTextArea.setEditable(false);
        frame.getContentPane().add(outputTextArea);

     
        JPanel School_Picture = new JPanel();
        School_Picture.setBounds(20, 250, 201, 98);
        frame.getContentPane().add(School_Picture);

        
        Submit.addActionListener(e -> {

            String firstName = First_Name.getText();
            String lastName = Last_name.getText();
            String grade = Grade.getSelectedItem().toString();
            String school = School.getSelectedItem().toString();

            outputTextArea.setText(
                firstName + " " + lastName
                + " is in grade: " + grade
                + "\nand goes to " + school + " high school."
            );

        });
    }
}





