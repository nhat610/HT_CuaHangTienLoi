package custom_Gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class GradientPanelLeftRight extends JPanel{
	private Color color1;
    private Color color2;
    private int radius;


	public GradientPanelLeftRight( int radius, Color color1, Color color2) {
		super();
		this.color1 = color1;
		this.color2 = color2;
		this.radius = radius;
	}
	
	
	 @Override
	    protected void paintComponent(Graphics g) {
	        super.paintComponent(g);
	        Dimension arcs = new Dimension(radius, radius);
	        int width = getWidth();
	        int height = getHeight();
	        Graphics2D graphics = (Graphics2D) g;
	        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	        GradientPaint gradient = new GradientPaint(0, 0, color1, width, height, color2);
	        graphics.setPaint(gradient);
	        
	        // Vẽ hình tròn
	        graphics.fillRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);
	        graphics.drawRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);
	    }
}
