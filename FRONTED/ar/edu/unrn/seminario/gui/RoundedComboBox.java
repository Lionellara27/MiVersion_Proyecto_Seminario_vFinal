package ar.edu.unrn.seminario.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RoundedComboBox extends JComboBox<String>{
   
	private static final long serialVersionUID = 1L;

	// Renderer personalizado para redondear el JComboBox
    static class RoundedComboBoxRenderer extends JLabel implements ListCellRenderer<Object> {
        public RoundedComboBoxRenderer() {
            setOpaque(true);
            setBorder(new EmptyBorder(5, 10, 5, 10));
        }

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            setText(value == null ? "" : value.toString());
            setFont(new Font("Arial", Font.PLAIN, 14));
            if (isSelected) {
                setBackground(new Color(100, 150, 255));
                setForeground(Color.WHITE);
            } else {
                setBackground(Color.WHITE);
                setForeground(Color.BLACK);
            }
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Bordes redondeados
            super.paintComponent(g2);
            g2.dispose();
        }
    }
}


