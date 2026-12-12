package threads;

import MidtermOOP.Player;
import game.ResourceBank;

/**
 *
 * @author kenzyelsebaie
 */
public class GoldMine implements Runnable {
    private Player MyPlayer;
    private ResourceBank Bank;
    private boolean Running;

    public GoldMine(Player player, ResourceBank bank) {
        MyPlayer = player;
        Bank = bank;
        Running = true;
    }

    @Override
    public void run() {
        while (Running) {
            try {
                Thread.sleep(4000);
            } catch (InterruptedException e) {
            }
            if (Running) {
                Bank.AddGold(5 * MyPlayer.getLevel());
            }
        }
    }

    public void StopMine() {
        Running = false;
    }
}
