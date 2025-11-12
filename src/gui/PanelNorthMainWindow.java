package gui;

import java.awt.Dimension;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelNorthMainWindow extends JPanel {
        
    private JLabel lblPicture;

    public PanelNorthMainWindow() {
        // Scale to full width (800) and double height for NORTH region
        int targetW = 800;
        int targetH = 250;
        setPreferredSize(new Dimension(targetW, targetH));
        setBackground(GUIUtils.getSecondaryColor());

        lblPicture = new JLabel();
        lblPicture.setHorizontalAlignment(SwingConstants.CENTER);
        lblPicture.setVerticalAlignment(SwingConstants.CENTER);

        ImageIcon originalIcon = new ImageIcon("resource/picture/principalMain.png");
        if (originalIcon.getIconWidth() > 0 && originalIcon.getIconHeight() > 0) {
            Image img = originalIcon.getImage().getScaledInstance(targetW, targetH, java.awt.Image.SCALE_SMOOTH);
            lblPicture.setIcon(new ImageIcon(img));
        } else {
            // fallback: show the icon as-is (or text if not found)
            if (new java.io.File("resource/picture/principalMain.png").exists()) {
                lblPicture.setIcon(originalIcon);
            } else {
                lblPicture.setText("[Imagen] ");
            }
        }
        add(lblPicture);
    }
}
