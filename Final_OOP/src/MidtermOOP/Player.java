/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author asus
 */
import java.util.ArrayList;

public class Player extends Person implements IDefeat, ILevelUp, IRank {
    private int Level;
    private int Wins;
    private int Losses;
    private int Gold;
    private Civilization Civ;
    private ArrayList<UnitGroup> UnitGroups;
    private ArrayList<Building> Buildings;
    private ArrayList<Upgrade> OwnedUpgrades;
    private Inventory Inventory;

    public Player(String name, String email, String password) {
        super(name, email, password);
        Level = 1;
        Wins = 0;
        Losses = 0;
        Gold = 0;
        UnitGroups = new ArrayList<UnitGroup>();
        Buildings = new ArrayList<Building>();
        OwnedUpgrades = new ArrayList<Upgrade>();
    }

    public void ChooseCiv(Civilization civ) {
        Civ = civ;
    }

    public int CalcScore() {
        return Wins * 100 + Level * 10 - Losses * 10;
    }

    public void LevelUp() {
        Level++;
    }

    @Override
    public boolean IsDefeated() {
        if (UnitGroups.size() == 0 && Buildings.size() == 0) {
            return true;
        }
        return false;
    }

    public boolean Checkout(Invoice invoice) {
        if (invoice != null) {
            return true;
        }
        return false;
    }

    public void BuyUpgrade(Upgrade upgrade) {
        if (upgrade != null && !OwnedUpgrades.contains(upgrade)) {
            OwnedUpgrades.add(upgrade);
        }
    }

    // use an upgrade the player owns on a building or a unit
    public void UseUpgrade(Upgrade upgrade, Entity entity) {
        if (OwnedUpgrades.contains(upgrade)) {
            upgrade.Apply(entity);
            OwnedUpgrades.remove(upgrade);
        }
    }

    // trade gold: the sender gives the amount
    public void SendTrade(TradeOffer tradeOffer) {
        if (tradeOffer.IsValid() && Gold >= tradeOffer.getAmount()) {
            Gold = Gold - tradeOffer.getAmount();
        }
    }

    // trade gold: the receiver accepts and gets the amount
    public void AcceptTrade(TradeOffer tradeOffer) {
        tradeOffer.Accept();
        if (tradeOffer.getStatus().equals("Accepted")) {
            Gold = Gold + tradeOffer.getAmount();
        }
    }

    public void AddGroup(UnitGroup group) {
        if (group != null && !UnitGroups.contains(group)) {
            UnitGroups.add(group);
        }
    }

    public void RemoveGroup(UnitGroup group) {
        UnitGroups.remove(group);
    }

    public UnitGroup FindGroup(String name) {
        for (int i = 0; i < UnitGroups.size(); i++) {
            if (UnitGroups.get(i).getName().equals(name)) {
                return UnitGroups.get(i);
            }
        }
        return null;
    }

    public int CountGroups() {
        return UnitGroups.size();
    }

    // all the units from all the groups
    public ArrayList<Unit> GetAllUnits() {
        ArrayList<Unit> all = new ArrayList<Unit>();
        for (int i = 0; i < UnitGroups.size(); i++) {
            UnitGroup g = UnitGroups.get(i);
            for (int j = 0; j < g.CountUnits(); j++) {
                all.add(g.findUnit(j));
            }
        }
        return all;
    }

    public void AddBuilding(Building building) {
        if (building != null && !Buildings.contains(building)) {
            Buildings.add(building);
        }
    }

    public void RemoveBuilding(Building building) {
        Buildings.remove(building);
    }

    public Building FindBuilding(String description) {
        for (int i = 0; i < Buildings.size(); i++) {
            if (Buildings.get(i).getDescription().equals(description)) {
                return Buildings.get(i);
            }
        }
        return null;
    }

    public int CountBuildings() {
        return Buildings.size();
    }

    // how many villagers all the player's houses can hold
    public int GetTotalCapacity() {
        int total = 0;
        for (int i = 0; i < Buildings.size(); i++) {
            if (Buildings.get(i) instanceof House) {
                House h = (House) Buildings.get(i);
                total = total + h.getCapacity();
            }
        }
        return total;
    }

    // the menu text (the main prints it)
    @Override
    public String GetMenu() {
        return "1) Choose civilization  2) Build  3) Battle  4) Shop  5) Trade  0) Logout";
    }

    public int getLevel() {
        return Level;
    }

    public void setLevel(int level) {
        if (level > 0) {
            Level = level;
        }
    }

    public int getWins() {
        return Wins;
    }

    public void setWins(int wins) {
        if (wins >= 0) {
            Wins = wins;
        }
    }

    public int getLosses() {
        return Losses;
    }

    public void setLosses(int losses) {
        if (losses >= 0) {
            Losses = losses;
        }
    }

    public int getGold() {
        return Gold;
    }

    public void setGold(int gold) {
        if (gold >= 0) {
            Gold = gold;
        }
    }

    public Civilization getCiv() {
        return Civ;
    }

    public void setCiv(Civilization civ) {
        Civ = civ;
    }

    public ArrayList<UnitGroup> getUnitGroups() {
        return UnitGroups;
    }

    public ArrayList<Building> getBuildings() {
        return Buildings;
    }

    public ArrayList<Upgrade> getOwnedUpgrades() {
        return OwnedUpgrades;
    }

    public Inventory getInventory() {
        return Inventory;
    }

    public void setInventory(Inventory inventory) {
        Inventory = inventory;
    }
}
