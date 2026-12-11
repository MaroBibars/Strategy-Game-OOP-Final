/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import game.GameManager;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 *
 * @author kenzyelsebaie
 */
// draws the player statistics: a bar chart and a pie for wins and losses
public class StatsPanel extends JPanel {
    private GameManager Game;
    private Color[] Colors = {Color.GREEN, Color.RED, Color.BLUE, Color.ORANGE, Color.MAGENTA, Color.PINK, Color.YELLOW};

    public StatsPanel(GameManager game) {
        Game = game;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int[] stats = Game.GetStatistics();
        String[] names = GameManager.GetStatisticNames();

        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        g.setColor(Color.BLACK);
        g.drawString("Statistics of " + Game.getPlayer().getName(), 20, 30);

        // the biggest number so all the bars fit
        int max = 1;
        for (int i = 0; i < stats.length; i++) {
            if (stats[i] > max) {
                max = stats[i];
            }
        }

        // axes
        int baseY = 330;
        g.drawLine(40, baseY, 470, baseY);
        g.drawLine(40, 60, 40, baseY);

        // bars
        g.setFont(new Font("SansSerif", Font.PLAIN, 12));
        for (int i = 0; i < stats.length; i++) {
            int h = stats[i] * 250 / max;
            int x = 55 + i * 60;
            g.setColor(Colors[i]);
            g.fillRect(x, baseY - h, 40, h);
            g.setColor(Color.BLACK);
            g.drawRect(x, baseY - h, 40, h);
            g.drawString(String.valueOf(stats[i]), x + 5, baseY - h - 5);
            g.drawString(names[i], x, baseY + 18);
        }

        // pie of wins and losses
        int wins = stats[0];
        int losses = stats[1];
        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        g.drawString("Wins vs Losses", 540, 90);
        if (wins + losses == 0) {
            g.setColor(Color.LIGHT_GRAY);
            g.fillOval(530, 110, 150, 150);
            g.setColor(Color.BLACK);
            g.drawString("No battles yet", 555, 290);
        } else {
            int winAngle = wins * 360 / (wins + losses);
            g.setColor(Color.GREEN);
            g.fillArc(530, 110, 150, 150, 90, winAngle);
            g.setColor(Color.RED);
            g.fillArc(530, 110, 150, 150, 90 + winAngle, 360 - winAngle);
            g.setColor(Color.BLACK);
            g.drawOval(530, 110, 150, 150);
            g.drawString("Wins: " + wins + "   Losses: " + losses, 535, 290);
        }
    }
}
