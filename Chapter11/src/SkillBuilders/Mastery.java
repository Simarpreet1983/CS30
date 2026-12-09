
package SkillBuilders;

import javax.swing.*;
import java.io.*;

public class Mastery {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Grade Application");
        frame.setSize(500, 500);
        frame.setLayout(null);

        String[] names = {"Student Name:", "Grade Level:", "Semester Number:",
                          "Grade 1:", "Grade 2:", "Grade 3:", "Grade 4:", "Average:"};

        JTextField[] fields = new JTextField[8];

        
        for (int i = 0; i < 8; i++) {
            JLabel label = new JLabel(names[i]);
            label.setBounds(10, 10 + i * 30, 130, 25);
            frame.add(label);

            fields[i] = new JTextField();
            fields[i].setBounds(140, 10 + i * 30, 300, 25);
            frame.add(fields[i]);
        }

        fields[7].setEditable(false);

        JTextArea output = new JTextArea();
        JScrollPane scroll = new JScrollPane(output);
        scroll.setBounds(10, 260, 430, 130);
        frame.add(scroll);

        JButton save = new JButton("Save to File");
        save.setBounds(50, 410, 130, 30);
        frame.add(save);

        JButton view = new JButton("View File Contents");
        view.setBounds(200, 410, 170, 30);
        frame.add(view);

        
        save.addActionListener(e -> {
            try {
                double g1 = Double.parseDouble(fields[3].getText());
                double g2 = Double.parseDouble(fields[4].getText());
                double g3 = Double.parseDouble(fields[5].getText());
                double g4 = Double.parseDouble(fields[6].getText());

                double average = (g1 + g2 + g3 + g4) / 4;

                fields[7].setText(average + "%");

                String info = "";

                for (int i = 0; i < 8; i++) {
                    info += names[i] + " " + fields[i].getText() + " ";
                }

                FileWriter writer = new FileWriter("StudentGrades.txt", true);
                writer.write(info + "\n");
                writer.close();

                JOptionPane.showMessageDialog(frame, "Data saved successfully!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid grades!");
            }
        });


        view.addActionListener(e -> {
            try {
                BufferedReader reader = new BufferedReader(
                    new FileReader("StudentGrades.txt"));

                output.setText("");
                String line;

                while ((line = reader.readLine()) != null) {
                    output.append(line + "\n");
                }

                reader.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "No saved records found!");
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
