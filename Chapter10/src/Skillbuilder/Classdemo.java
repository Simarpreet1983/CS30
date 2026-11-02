package Skillbuilder;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

public class Classdemo {

	private JFrame frame;
	private JTextField GR1;
	private JTextField GR3;
	private JTextField GR2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Classdemo window = new Classdemo();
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
	public Classdemo() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 488);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		GR1 = new JTextField();
		GR1.addKeyListener(new KeyAdapter() 
		{
			@Override
			public void keyTyped(KeyEvent e) 
			{
				if(GR1.getText().equals("First Grade"))
				{
					GR1.setText("");
				}
			}
		});
		GR1.setText("First Grade");
		GR1.setBounds(123, 70, 123, 28);
		panel.add(GR1);
		GR1.setColumns(10);
		
		GR3 = new JTextField();
		GR3.addKeyListener(new KeyAdapter() 
		{
			@Override
			public void keyTyped(KeyEvent e) 
			{
				
				if(GR3.getText().equals("Third Grade"))
				{
					GR3.setText("");
				}
				
			}
			
			
			
			
		});
		
		
		
		JLabel Display = new JLabel("Display");
		Display.setBounds(97, 289, 190, 14);
		panel.add(Display);
		
		
		GR3.setText("Third Grade");
		GR3.setColumns(10);
		GR3.setBounds(123, 126, 123, 28);
		panel.add(GR3);
		
		GR2 = new JTextField();
		GR2.setText("Second Grade");
		GR2.addKeyListener(new KeyAdapter() 
		{
			@Override
			public void keyTyped(KeyEvent e) 
			{
				if(GR2.getText().equals("Second Grade"))
				{
					GR2.setText("");
				}
				
			}
		});
		GR2.setColumns(10);
		GR2.setBounds(123, 97, 123, 28);
		panel.add(GR2);
		
		JButton btnNewButton = new JButton("Average");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{
				String g1 = GR1.getText();
				String g2 = GR2.getText();
				String g3 = GR3.getText();
				
				double g11 = Double.parseDouble(g1);
				double g12 = Double.parseDouble(g2);
				double g13 = Double.parseDouble(g3);
				
				double avg = (g11 + g12 + g13)/3;
				
				DecimalFormat dc = new DecimalFormat("0.0");
				
				Display.setText("Average"+ dc.format(avg));
				
			}
		});
		btnNewButton.setBounds(312, 70, 89, 84);
		panel.add(btnNewButton);
		
		
	}
}
