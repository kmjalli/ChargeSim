import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MyFrame extends JFrame{

	ImagePanel imagePanel;

	public MyFrame(){
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(1200, 600);
		this.setTitle("App");
		this.setLocationRelativeTo(null);
		
		JPanel container = new JPanel();
		JPanel editingPanel = new JPanel();
		
		FlowLayout layout = new FlowLayout();
		container.setLayout(new BorderLayout());
		
		FlowLayout fl = new FlowLayout();
		editingPanel.setLayout(fl);
		
		imagePanel = new ImagePanel();
		imagePanel.setPreferredSize(new Dimension(200, 200));
		imagePanel.setLayout(null);
		
		JButton addPButton = new JButton("Add Positive");
		addPButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				double charge = Double.parseDouble(JOptionPane.showInputDialog("What is the charge?"));
				imagePanel.addIcon("P.png", charge);
				repaint();
				revalidate();
			}
		});
		addPButton.setBounds(0, 0, 100, 50);
		editingPanel.add(addPButton);
		
		JButton addNButton = new JButton("Add Negative");
		addNButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				double charge = Double.parseDouble(JOptionPane.showInputDialog("What is the charge?"));
				imagePanel.addIcon("N.png", charge);
				repaint();
				revalidate();
			}
		});
		addNButton.setBounds(0, 70, 100, 50);
		editingPanel.add(addNButton);
		
		JButton addTestButton = new JButton("Add Test Charge");
		addTestButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				double charge = Double.parseDouble(JOptionPane.showInputDialog("What is the charge?"));
				imagePanel.addIcon("TestPoint.png", charge);
				repaint();
				revalidate();
			}
		});
		addTestButton.setBounds(0, 140, 100, 50);
		editingPanel.add(addTestButton);
		
		JButton resetButton = new JButton("Reset");
		resetButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				imagePanel.clear();
				repaint();
				revalidate();
			}
		});
		resetButton.setBounds(0, 210, 100, 50);
		editingPanel.add(resetButton);
		
		JButton calculateButton = new JButton("Calculate");
		calculateButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				imagePanel.calculate();
			}
		});
		calculateButton.setBounds(0, 280, 100, 50);
		editingPanel.add(calculateButton);
		
		JLabel note1 = new JLabel("1 grid unit");
		editingPanel.add(note1);
		JLabel note2 = new JLabel("is equal to");
		editingPanel.add(note2);
		JLabel note3 = new JLabel("1 meter");
		editingPanel.add(note3);
		
		editingPanel.setPreferredSize(new Dimension(150, 600));
		container.add(editingPanel, BorderLayout.WEST);
		container.add(imagePanel);
		
		add(container);
		this.setResizable(false);
		this.setVisible(true);
	}
	
	public void calculate(){
		imagePanel.calculate();
	}
	
}
