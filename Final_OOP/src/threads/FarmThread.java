/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import MidtermOOP.Farm;
import game.ResourceBank;

/**
 *
 * @author kenzyelsebaie
 */
// first way: extends Thread
// the farm keeps making food every 3 seconds while the player is playing
public class FarmThread extends Thread {
    private Farm MyFarm;
    private ResourceBank Bank;
    private boolean Running;

    public FarmThread(Farm farm, ResourceBank bank) {
        MyFarm = farm;
        Bank = bank;
        Running = true;
    }

    @Override
    public void run() {
        while (Running) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
            }
            if (Running) {
                Bank.AddFood(MyFarm.Produce());
            }
        }
    }

    public void StopFarm() {
        Running = false;
    }
}
