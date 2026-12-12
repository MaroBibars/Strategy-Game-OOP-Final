package gui;

import MidtermOOP.Player;
import exceptions.NotEnoughResourcesException;
import game.GameManager;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import network.GameClient;
import threads.FarmThread;
import threads.GoldMine;

/**
 *
 * @author kenzyelsebaie
 */
public class GameForm extends JFrame {
    public GameManager Game;
    public FarmThread Farmer;
    public GoldMine Mine;
    public StatusUpdater Updater;

    public JLabel WelcomeLabel;
    public JLabel StatusLabel;
    public JTextArea LogArea;
    public JComboBox UnitBox;
    public JComboBox BuildBox;
    public JComboBox UpgradeBox;
    public JTextField VoucherField;

    public JButton FarmButton;
    public JButton TrainButton;
    public JButton AttackButton;
    public JButton LevelButton;
    public JButton BuildButton;
    public JButton ShopButton;
    public JButton ReportButton;
    public JButton SaveButton;
    public JButton LoadButton;
    public JButton OnlineButton;
    public JButton StatsButton;
    public JButton LogoutButton;

    public GameForm(Player player, String civName) {
        Game = new GameManager(player, civName);
        setTitle("Strategy Game - " + player.getName());
        setSize(900, 520);

        JPanel north = new JPanel(new GridLayout(2, 1));
        WelcomeLabel = new JLabel("  Welcome " + player.getName() + ", you are playing with the " + Game.getCiv().getName());
        WelcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        StatusLabel = new JLabel("  " + Game.GetStatus());
        StatusLabel.setForeground(Color.BLUE);
        north.add(WelcomeLabel);
        north.add(StatusLabel);

        LogArea = new JTextArea(15, 40);
        LogArea.setEditable(false);
        LogArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JPanel east = new JPanel(new GridLayout(12, 1));
        FarmButton = new JButton("Farm");
        TrainButton = new JButton("Train unit");
        AttackButton = new JButton("Attack");
        LevelButton = new JButton("Level up");
        BuildButton = new JButton("Build");
        ShopButton = new JButton("Buy upgrade");
        ReportButton = new JButton("Report");
        SaveButton = new JButton("Save game");
        LoadButton = new JButton("Load game");
        OnlineButton = new JButton("Send score online");
        StatsButton = new JButton("Statistics");
        LogoutButton = new JButton("Logout");
        JButton[] all = {FarmButton, TrainButton, AttackButton, LevelButton, BuildButton, ShopButton,
            ReportButton, SaveButton, LoadButton, OnlineButton, StatsButton, LogoutButton};
        GameHandler handler = new GameHandler();
        for (int i = 0; i < all.length; i++) {
            east.add(all[i]);
            all[i].addActionListener(handler);
        }

        JPanel south = new JPanel();
        UnitBox = new JComboBox();
        UnitBox.addItem("Archer");
        UnitBox.addItem("Cavalry");
        UnitBox.addItem("Defender");
        BuildBox = new JComboBox();
        BuildBox.addItem("House");
        BuildBox.addItem("Wall");
        UpgradeBox = new JComboBox();
        UpgradeBox.addItem("Health");
        UpgradeBox.addItem("Attack");
        UpgradeBox.addItem("Speed");
        UpgradeBox.addItem("Armor");
        VoucherField = new JTextField("SAVE10", 8);
        south.add(new JLabel("Unit:"));
        south.add(UnitBox);
        south.add(new JLabel("Build:"));
        south.add(BuildBox);
        south.add(new JLabel("Upgrade:"));
        south.add(UpgradeBox);
        south.add(new JLabel("Voucher:"));
        south.add(VoucherField);

        this.add(north, BorderLayout.NORTH);
        this.add(LogArea, BorderLayout.CENTER);
        this.add(east, BorderLayout.EAST);
        this.add(south, BorderLayout.SOUTH);

        Farmer = new FarmThread(Game.getFarm(), Game.getBank());
        Mine = new GoldMine(player, Game.getBank());
        Updater = new StatusUpdater();
        Farmer.start();
        Thread mineThread = new Thread(Mine);
        mineThread.start();
        Thread updaterThread = new Thread(Updater);
        updaterThread.start();

        ShowMessage("Game started. The farm makes food and the mine makes gold by themselves.");
    }

    public void ShowMessage(String msg) {
        LogArea.setText(msg);
        StatusLabel.setText("  " + Game.GetStatus());
    }

    public void StopThreads() {
        Farmer.StopFarm();
        Mine.StopMine();
        Updater.Running = false;
    }

    private class GameHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource().equals(FarmButton)) {
                    ShowMessage(Game.Farm());
                }
                if (e.getSource().equals(TrainButton)) {
                    ShowMessage(Game.Train((String) UnitBox.getSelectedItem()));
                }
                if (e.getSource().equals(AttackButton)) {
                    ShowMessage(Game.Attack());
                }
                if (e.getSource().equals(LevelButton)) {
                    ShowMessage(Game.LevelUp());
                }
                if (e.getSource().equals(BuildButton)) {
                    ShowMessage(Game.Build((String) BuildBox.getSelectedItem()));
                }
                if (e.getSource().equals(ShopButton)) {
                    ShowMessage(Game.BuyUpgrade((String) UpgradeBox.getSelectedItem(), VoucherField.getText()));
                }
                if (e.getSource().equals(ReportButton)) {
                    ShowMessage(Game.Report());
                }
                if (e.getSource().equals(SaveButton)) {
                    ShowMessage(Game.Save());
                }
                if (e.getSource().equals(LoadButton)) {
                    ShowMessage(Game.Load());
                }
                if (e.getSource().equals(OnlineButton)) {
                    GameClient client = new GameClient();
                    String reply = client.SendScore(Game.getPlayer().getName(), Game.GetScore());
                    ShowMessage(reply);
                }
                if (e.getSource().equals(StatsButton)) {
                    StatsForm stats = new StatsForm(Game);
                    stats.setVisible(true);
                }
                if (e.getSource().equals(LogoutButton)) {
                    StopThreads();
                    Game.getPlayer().Logout();
                    LoginForm login = new LoginForm();
                    login.setDefaultCloseOperation(3);
                    login.setVisible(true);
                    dispose();
                }
            } catch (NotEnoughResourcesException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Not enough", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public class StatusUpdater implements Runnable {
        public boolean Running = true;

        @Override
        public void run() {
            while (Running) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                }
                StatusLabel.setText("  " + Game.GetStatus());
            }
        }
    }
}
