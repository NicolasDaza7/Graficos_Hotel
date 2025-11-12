package gui;

import java.awt.Dimension;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelLeftLoginWindow extends JPanel {
    
    private JLabel lblPicture;

    public PanelLeftLoginWindow() {
        // use a fixed preferred size so scaling has a target
        int targetW = 250;
        int targetH = 300;
        setPreferredSize(new Dimension(targetW, targetH));
        setBackground(GUIUtils.getPrincipalcolor());

        lblPicture = new JLabel();
        lblPicture.setHorizontalAlignment(SwingConstants.CENTER);
        lblPicture.setVerticalAlignment(SwingConstants.CENTER);

        ImageIcon originalIcon = new ImageIcon("resource/picture/login.png");
        if (originalIcon.getIconWidth() > 0 && originalIcon.getIconHeight() > 0) {
            Image img = originalIcon.getImage().getScaledInstance(targetW, targetH, java.awt.Image.SCALE_SMOOTH);
            lblPicture.setIcon(new ImageIcon(img));
        } else {
            // fallback: show the icon as-is (or text if not found)
            if (new java.io.File("resource/picture/login.png").exists()) {
                lblPicture.setIcon(originalIcon);
            } else {
                lblPicture.setText("[Imagen] ");
            }
        }
        add(lblPicture);
    }
}
