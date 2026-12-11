/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

import java.util.ArrayList;

/**
 *
 * @author asus
 */
public class Admin extends Person {
    private int AdminId;
    private ArrayList<Civilization> Civilizations = new ArrayList<Civilization>();
    private ArrayList<Upgrade> Upgrades = new ArrayList<Upgrade>();
    private ArrayList<Player> BannedPlayers = new ArrayList<Player>();

    public Admin(String name, String email, String password, int adminId) {
        super(name, email, password);
        AdminId = adminId;
    }

    public void AddCivilization(Civilization civilization) {
        Civilizations.add(civilization);
    }

    public void AddUpgrade(Upgrade upgrade) {
        Upgrades.add(upgrade);
    }

    public void RemoveUpgrade(Upgrade upgrade) {
        Upgrades.remove(upgrade);
    }

    public void BanPlayer(Player player) {
        BannedPlayers.add(player);
        player.Logout();
    }

    @Override
    public String GetMenu() {
        return "1) Add civilization  2) Add upgrade  3) Remove upgrade  4) Ban player  0) Logout";
    }

    public int getAdminId() { return AdminId; }
    public void setAdminId(int adminId) { AdminId = adminId; }
    public ArrayList<Civilization> getCivilizations() { return Civilizations; }
    public ArrayList<Upgrade> getUpgrades() { return Upgrades; }
    public ArrayList<Player> getBannedPlayers() { return BannedPlayers; }
}
