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
            Chart.repaint();
        }
    }
}
