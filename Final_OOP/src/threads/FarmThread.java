package threads;

import MidtermOOP.Farm;
import game.ResourceBank;

/**
 *
 * @author kenzyelsebaie
 */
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
