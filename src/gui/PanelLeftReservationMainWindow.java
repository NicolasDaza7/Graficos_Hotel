package gui;

import java.awt.Dimension;
import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelLeftReservationMainWindow extends JPanel {
    
    private JLabel lblPicture;
    
    public PanelLeftReservationMainWindow() {
        setPreferredSize(new Dimension(250, 300));
        setBackground(GUIUtils.getPrincipalcolor());
        
        lblPicture = new JLabel();
        lblPicture.setHorizontalAlignment(SwingConstants.CENTER);
        lblPicture.setVerticalAlignment(SwingConstants.CENTER);
        
        int targetW = 250;
        int targetH = 300;
        ImageIcon originalIcon = new ImageIcon("resource/picture/reservas.png");
        if (originalIcon.getIconWidth() > 0 && originalIcon.getIconHeight() > 0) {
            Image img = originalIcon.getImage().getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
            lblPicture.setIcon(new ImageIcon(img));
        } else {
            if (new File("resource/picture/reservas.png").exists()) {
                lblPicture.setIcon(originalIcon);
            } else {
                lblPicture.setText("[Reservas]");
            }
        }
        
        this.add(lblPicture);
    }
}
