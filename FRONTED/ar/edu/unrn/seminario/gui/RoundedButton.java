package ar.edu.unrn.seminario.gui;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

class RoundedButton extends JButton {
	private static final long serialVersionUID = 1L;

	public RoundedButton(String text) {
        super(text);
        setOpaque(false);
        setForeground(Color.BLACK);         
        setBackground(Color.WHITE);        
        setFocusPainted(false);             
        setBorderPainted(false);           
        setPreferredSize(new Dimension(110, 35));
	   setContentAreaFilled(false);
	    setBorderPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
    	Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.BLACK);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        g2.setColor(Color.WHITE);
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getAscent()) / 2 - 2;
        g2.drawString(getText(), x, y);
        g2.dispose();
        revalidate();
    }

    @Override
    protected void paintBorder(Graphics g) {
	            Graphics2D g2 = (Graphics2D) g.create();
	            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	            g2.setColor(Color.BLACK);
	            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
	            g2.setColor(Color.WHITE);
	            FontMetrics fm = g2.getFontMetrics();
	            int x = (getWidth() - fm.stringWidth(getText())) / 2;
	            int y = (getHeight() + fm.getAscent()) / 2 - 2;
	            g2.drawString(getText(), x, y);
	            g2.dispose();
	            revalidate();
	        }
    }


