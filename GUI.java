package ourfirstgui;

import java.awt.GridLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

public class GUI implements ActionListener {
	private int count =0;
	private JLabel label;
	private JFrame frame;
	JPanel panel;

    public GUI() {

        JFrame frame = new JFrame();
        
        JButton button = new JButton("click me");
        button.addActionListener((ActionListener) this);
        label = new JLabel("Number of clicks : 0");
        JPanel panel= new JPanel();
		panel.setLayout(new GridLayout(0,1));
		panel.add(button);
		panel.add(label);

        
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("My GUI");
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new GUI();
    }
   

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		count++;
    	Label label2 = new Label();
		label2.setText("Number of clicks :"+count);
    	
    }
		
	}
    

	