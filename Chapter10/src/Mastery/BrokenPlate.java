package Mastery;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BrokenPlate {

    String FIRST_PRIZE = "tiger plush";
    String CONSOLATION_PRIZE = "sticker";

    ImageIcon Image1 = new ImageIcon(getClass().getResource("/Mastery/plates_all_broken.gif"));
    ImageIcon Image2 = new ImageIcon(getClass().getResource("/Mastery/placeholder.gif"));
    ImageIcon Image3 = new ImageIcon(getClass().getResource("/Mastery/plates_two_broken.gif"));
    ImageIcon Image4 = new ImageIcon(getClass().getResource("/Mastery/plates.gif"));
    ImageIcon Image5 = new ImageIcon(getClass().getResource("/Mastery/sticker.gif"));
    ImageIcon Image6 = new ImageIcon(getClass().getResource("/Mastery/tiger_plush.gif"));

    private JFrame frame;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    BrokenPlate window = new BrokenPlate();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public BrokenPlate() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        frame.getContentPane().add(panel);
        panel.setLayout(null);

        JLabel plate1 = new JLabel("");
        plate1.setIcon(Image4);
        plate1.setBounds(20, 30, 120, 100);
        panel.add(plate1);

        JLabel plate2 = new JLabel("");
        plate2.setIcon(Image4);
        plate2.setBounds(150, 30, 120, 100);
        panel.add(plate2);

        JLabel plate3 = new JLabel("");
        plate3.setIcon(Image4);
        plate3.setBounds(280, 30, 120, 100);
        panel.add(plate3);

        JButton Play = new JButton("Play");
        Play.setBounds(170, 145, 96, 29);
        panel.add(Play);

        JLabel prizeLab = new JLabel("");
        prizeLab.setBounds(100, 190, 250, 100);
        panel.add(prizeLab);

        Play.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (Play.getText().equals("Play")) {

                    String prize = start();

                    if (prize.equals(FIRST_PRIZE)) {
                        plate1.setIcon(Image1);
                        plate2.setIcon(Image1);
                        plate3.setIcon(Image1);
                        prizeLab.setIcon(Image6);
                    } else {
                        plate1.setIcon(Image3);
                        plate2.setIcon(Image3);
                        plate3.setIcon(Image4);
                        prizeLab.setIcon(Image5);
                    }

                    prizeLab.setText("You win: " + prize);
                    Play.setText("Play Again");

                } else {
                    plate1.setIcon(Image4);
                    plate2.setIcon(Image4);
                    plate3.setIcon(Image4);
                    prizeLab.setIcon(Image2);
                    prizeLab.setText("");
                    Play.setText("Play");
                }
            }
        });
    }

    protected String start() {
        if (Math.random() < 0.5) {
            return FIRST_PRIZE;
        } else {
            return CONSOLATION_PRIZE;
        }
    }
}








