import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.lang.Math;

public class ImagePanel extends JPanel{
	
	ArrayList<JLabel> images;
	ArrayList<Double> charges;
	int x, y;
	Integer testCharge;
	
	public ImagePanel(){
		super();
		images = new ArrayList<JLabel>();
		charges = new ArrayList<Double>();
		
	}
	
	@Override
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		g.setColor(Color.BLACK);
		final int GAP = 50;
		for(int i = 15; i < 1200; i+=GAP){
			g.drawLine(i, 0, i, 600);
		}
		for(int i = 15; i < 600; i+=GAP){
			g.drawLine(0, i, 1200, i);
		}
	}
	
	public void clear(){
		for(int i = 0; !images.isEmpty(); ){
			remove(images.get(i));
			images.remove(i);
			charges.remove(i);
			testCharge = null;
		}
	}
	
	public void addIcon(String str, double charge){
		
		if(str.charAt(0) == 'P' && charge > 0 || 
			str.charAt(0) == 'N' && charge < 0 || str.charAt(0) == 'T'){

			if(str.charAt(0) == 'T')
				if(testCharge != null)
					return;
				else
					testCharge = charges.size();
			JLabel image = new JLabel(new ImageIcon(str));
			image.setBounds(0, 0, 30, 30);
			image.setOpaque(false);
			images.add(image);
			charges.add(charge);
			
			image.addMouseListener(new MouseAdapter(){
				public void mousePressed(MouseEvent e){
					x = e.getLocationOnScreen().x - image.getX();
					y = e.getLocationOnScreen().y - image.getY();
				}
				public void mouseReleased(MouseEvent e){
					int pX, pY;
					pX = e.getLocationOnScreen().x-x;
					pY = e.getLocationOnScreen().y-y;
					x = (int)(Math.round((pX)/50.0) * 50);
					y = (int)(Math.round((pY)/50.0) * 50);
					
					image.setLocation(x, y);
				}
				public void mouseClicked(MouseEvent e){
					JOptionPane.showMessageDialog(new JFrame(), "The charge is " + charges.get(images.indexOf(image)));
				}
			});
			image.addMouseMotionListener(new MouseMotionAdapter(){
				public void mouseDragged(MouseEvent e){
					image.setLocation(e.getLocationOnScreen().x - x, e.getLocationOnScreen().y - y);
					x = e.getLocationOnScreen().x - image.getX();
					y = e.getLocationOnScreen().y - image.getY();
				}
			});
			
			add(images.get(images.size()-1));
			repaint();
		} else {
			JOptionPane.showMessageDialog(new JFrame(), "Incorrect. Try again.");
		}
	}
	
	public void calculate(){
		double forceX = 0, forceY = 0;
		for(int i = 0; i < images.size(); i++){
			if(i == testCharge)
				continue;
			
			double[] f = calculateForce(i, testCharge);
			
			double force = f[0];
			double r = f[1];
			
			forceX += force * (images.get(testCharge).getX() - images.get(i).getX())/50 / r;
			
			forceY += force * (images.get(i).getY() - images.get(testCharge).getY())/50 / r;
			
		}
		
		double force = Math.sqrt(Math.pow(forceX,2)+Math.pow(forceY,2));
		
		double angle = Math.toDegrees(Math.acos(forceX/force));
		if(forceY < 0)
			angle = 360 - angle;
			
		JOptionPane.showMessageDialog(new JFrame(), force + "N at " + angle + " degrees over the positive x-axis");
		
	}
	
	public double[] calculateForce(int indexOfCharge, int indexOfTest){
		int chargeX = images.get(indexOfCharge).getX();
		int chargeY = images.get(indexOfCharge).getY();
		int testX = images.get(indexOfTest).getX();
		int testY = images.get(indexOfTest).getY();
		
		double r = Math.sqrt(Math.pow((chargeX-testX)/50.0, 2.0) + Math.pow((chargeY-testY)/50.0, 2.0));
		double force = 1000000000 * 8.99 * charges.get(indexOfCharge) * charges.get(indexOfTest) / Math.pow(r,2.0);
		
		return new double[]{force, r};
	}
}









