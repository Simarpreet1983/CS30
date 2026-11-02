package Skillbuilder;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RollDie {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RollDie window = new RollDie();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public RollDie() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
	ImageIcon die1 = new ImageIcon("../Chapter10/src/Skillbuilder/die1.gif");
	ImageIcon die2 = new ImageIcon("../Chapter10/src/Skillbuilder/die2.gif");
	ImageIcon die3 = new ImageIcon("../Chapter10/src/Skillbuilder/die3.gif");
	ImageIcon die4 = new ImageIcon("../Chapter10/src/Skillbuilder/die4.gif");
	ImageIcon die5 = new ImageIcon("../Chapter10/src/Skillbuilder/die5.gif");
	ImageIcon die6 = new ImageIcon("../Chapter10/src/Skillbuilder/die6.gif");
		
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		JLabel DieFace = new JLabel("");
		DieFace.setBounds(35, 116, 108, 96);
		panel.add(DieFace);	
		
		JLabel DieFace2 = new JLabel("");
		DieFace2.setBounds(166, 116, 108, 96);
		panel.add(DieFace2);
		
		JButton Roll = new JButton("RollDie");
		Roll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			
		{
				int newRoll, newRoll2;
				
				newRoll = (int)(6 * Math.random() + 1);
				
				if(newRoll ==1)
				
				{
					DieFace.setIcon(die1);
				}
				
				
				else if(newRoll ==2)
				{
					DieFace.setIcon(die2);
				}
				
				
				else if(newRoll ==3)
				{
					DieFace.setIcon(die3);
				}
				
				
				else if(newRoll ==4)
				{
					DieFace.setIcon(die4);
				}
				
				
				else if(newRoll ==5)
				{
					DieFace.setIcon(die5);
				}
				
				
				
				else if(newRoll ==6)
				{
					DieFace.setIcon(die6);
				}
		
			
				

				newRoll2 = (int)(6 * Math.random() + 1);
				
				if(newRoll2 ==1)
				
				{
					DieFace2.setIcon(die1);
				}
				
				
				else if(newRoll2 ==2)
				{
					DieFace2.setIcon(die2);
				}
				
				
				else if(newRoll2 ==3)
				{
					DieFace2.setIcon(die3);
				}
				
				
				else if(newRoll2 ==4)
				{
					DieFace2.setIcon(die4);
				}
				
				
				else if(newRoll2 ==5)
				{
					DieFace2.setIcon(die5);
				}
				
				
				
				else if(newRoll2 ==6)
				{
					DieFace2.setIcon(die6);
				}
		
				
				
				
				
				
				
				
		}
			
		});
	
		Roll.setBounds(127, 5, 154, 47);
		Roll.setFont(new Font("Snap ITC", Font.PLAIN, 11));
		panel.add(Roll);
		
	
	}
}
