/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanjava.custom;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class JPictureBox extends JPanel {

    public enum SizeMode {
        NORMAL, STRETCH, CENTER, ZOOM, FILL
    }

    private Image image;
    private SizeMode sizeMode = SizeMode.STRETCH;

    public JPictureBox() {
        setPreferredSize(new Dimension(150, 150));
    }

    public void setImage(Image img) {
        this.image = img;
        repaint();
    }

    public void setImage(String path) {
        this.image = new ImageIcon(path).getImage();
        repaint();
    }

    public void setSizeMode(SizeMode mode) {
        this.sizeMode = mode;
        repaint();
    }

    public SizeMode getSizeMode() {
        return sizeMode;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image == null) return;

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int imgWidth = image.getWidth(null);
        int imgHeight = image.getHeight(null);

        switch (sizeMode) {
            case NORMAL -> g.drawImage(image, 0, 0, this);

            case CENTER -> {
                int x = (panelWidth - imgWidth) / 2;
                int y = (panelHeight - imgHeight) / 2;
                g.drawImage(image, x, y, this);
            }

            case STRETCH ->
                g.drawImage(image, 0, 0, panelWidth, panelHeight, this);

            case FILL -> {
                double scale = Math.max(
                        (double) panelWidth / imgWidth,
                        (double) panelHeight / imgHeight);
                int newW = (int) (imgWidth * scale);
                int newH = (int) (imgHeight * scale);
                int x = (panelWidth - newW) / 2;
                int y = (panelHeight - newH) / 2;
                g.drawImage(image, x, y, newW, newH, this);
            }

            case ZOOM -> {
                double scale = Math.min(
                        (double) panelWidth / imgWidth,
                        (double) panelHeight / imgHeight);
                int newW = (int) (imgWidth * scale);
                int newH = (int) (imgHeight * scale);
                int x = (panelWidth - newW) / 2;
                int y = (panelHeight - newH) / 2;
                g.drawImage(image, x, y, newW, newH, this);
            }
        }
    }
}
