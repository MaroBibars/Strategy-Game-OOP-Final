/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import game.GameManager;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

/**
 *
 * @author kenzyelsebaie
 */
// window that shows the statistics chart
public class StatsForm extends JFrame {
    public StatsPanel Chart;
    public JButton RefreshButton;

    public StatsForm(GameManager game) {
        setTitle("Statistics");
        setSize(740, 430);
        Chart = new StatsPanel(game);
        RefreshButton = new JButton("Refresh");
        this.add(Chart, BorderLayout.CENTER);
        this.add(RefreshButton, BorderLayout.SOUTH);
        RefreshButton.addActionListener(new RefreshHandler());
    }

    private class RefreshHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            Chart.repaint(); // calls paintComponent again with the new numbers
        }
    }
}
