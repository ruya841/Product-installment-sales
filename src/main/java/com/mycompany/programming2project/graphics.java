/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programming2project;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import javax.swing.JButton;

/**
 *
 * @author USER
 */
public class graphics extends JButton{
    private Color circleColor;  
    private String text; 

    //constractor
    public graphics(Color color, String text) {
        this.circleColor = color;
        this.text = text;         
        setContentAreaFilled(false); // تعطيل الخلفية الافتراضية
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(circleColor); 
        g.fillOval(0, 0, getWidth(), getHeight());
        g.setFont(new Font("Times New Roman", Font.BOLD, 16));  
       g.setColor(Color.WHITE);
    FontMetrics metrics = g.getFontMetrics(); // حساب حجم النص
    int x = (getWidth() - metrics.stringWidth(text)) / 2; // محاذاة أفقية
    int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent(); // محاذاة عمودية
    g.drawString(text, x, y);
    }

    // Overload
    public void setCircleColor(Color CoLoR) {
        this.circleColor = CoLoR;
        repaint();
    }
     // Overload
   public void setCircleColor(int r, int g, int b) {
        this.circleColor = new Color(r, g, b);
        repaint();
    }
}
