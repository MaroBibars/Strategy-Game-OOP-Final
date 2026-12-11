/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import MidtermOOP.Player;
import game.ResourceBank;

/**
 *
 * @author kenzyelsebaie
 */
// second way: implements Runnable
// the mine gives gold every 4 seconds, higher level = more gold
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
