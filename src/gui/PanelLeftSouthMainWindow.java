package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelLeftSouthMainWindow extends JPanel {

    private JLabel lblPicture;
    private JButton btnAdminRooms;

    public PanelLeftSouthMainWindow() {
        setPreferredSize(new Dimension(250, 180));
        setBackground(GUIUtils.getPrincipalcolor());
        setLayout(new BorderLayout());

        // Panel de imagen (CENTER) - se ajusta al tamaño del panel
        JPanel panelImage = new JPanel();
        panelImage.setBackground(GUIUtils.getPrincipalcolor());
        lblPicture = new JLabel();
        lblPicture.setHorizontalAlignment(SwingConstants.CENTER);
        lblPicture.setVerticalAlignment(SwingConstants.CENTER);
        
        ImageIcon originalIcon = new ImageIcon("resource/picture/habitaciones.png");
        // Usar tamaño dinámico basado en el panel disponible
        int targetW = 240;  // casi ancho completo del panel (250 - padding)
        int targetH = 265;  // altura disponible antes del botón
        
        if (originalIcon.getIconWidth() > 0 && originalIcon.getIconHeight() > 0) {
            Image img = originalIcon.getImage().getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
            lblPicture.setIcon(new ImageIcon(img));
        } else {
            if (new File("resource/picture/habitaciones.png").exists()) {
                lblPicture.setIcon(originalIcon);
            } else {
                lblPicture.setText("[Habitaciones]");
            }
        }
        panelImage.add(lblPicture);
        this.add(panelImage, BorderLayout.CENTER);

        // Botón (SOUTH)
        this.btnAdminRooms = new JButton("Administrar habitaciones");
        this.btnAdminRooms.setPreferredSize(new Dimension(250, 40));
        this.add(btnAdminRooms, BorderLayout.SOUTH);
    }

    public JButton getBtnAdminRooms() {
        return btnAdminRooms;
    }
}
