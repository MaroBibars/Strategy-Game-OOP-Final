/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import MidtermOOP.*;
import exceptions.NotEnoughResourcesException;
import files.BinaryFiles;
import files.GameSave;
import java.util.ArrayList;

/**
 *
 * @author kenzyelsebaie
 */
// all the game work is here (same idea as the midterm main)
// the forms only call these functions and show the message that comes back
public class GameManager {

    public static int GamesStarted = 0; // one copy for all the games
    public static final int UNIT_FOOD_COST = 30;
    public static final int HOUSE_GOLD_COST = 40;
    public static final int WALL_GOLD_COST = 30;
    public static final int WIN_GOLD = 50;

    private Player MyPlayer;
    private Civilization Civ;
    private ResourceBank Bank;
    private Farm MyFarm;
    private Barracks MyBarracks;
    private Tower MyTower;
    private House MyHouse;
    private Wall MyWall;
    private Wall EnemyWall;
    private GameMap Map;
    private Inventory Bag;
    private Wood MyWood;
    private Villager MyVillager;
    private UnitGroup Army;
    private ArrayList<String> History;
    private int NextX; // where the next building goes on the map

    public GameManager(Player player, String civName) {
        MyPlayer = player;
        if (civName.equals("Romans")) {
            Civ = new Romans();
        } else if (civName.equals("Vikings")) {
            Civ = new Vikings();
        } else {
            Civ = new Egyptians();
        }
        MyPlayer.ChooseCiv(Civ);
        Bank = new ResourceBank(150, 100);
        History = new ArrayList<String>();

        // the town
        MyFarm = new Farm(1, 1);
        MyBarracks = new Barracks(2, 2);
        MyTower = new Tower(3, 3);
        MyHouse = Civ.BuildHouse(4, 4);
        MyWall = Civ.BuildWall(5, 5);
        Map = new GameMap("Valley", "Desert", "Easy", 10, 10);
        Building[] town = {MyFarm, MyBarracks, MyTower, MyHouse, MyWall};
        for (int i = 0; i < town.length; i++) {
            Map.Place(town[i]);
            MyPlayer.AddBuilding(town[i]);
        }
        NextX = 6;

        // the resources
        Bag = new Inventory(10);
        MyWood = new Wood(100, 1000, "Oak");
        Bag.AddResource(new Food(100, 1000, 5));
        Bag.AddResource(MyWood);
        Bag.AddResource(new Stone(100, 1000, 3));
        MyPlayer.setInventory(Bag);

        MyVillager = new Villager();
        Army = new UnitGroup("Army", 10);
        MyPlayer.AddGroup(Army);
        EnemyWall = new Vikings().BuildWall(9, 9);

        GamesStarted++;
        AddHistory(MyPlayer.getName() + " started a game with the " + Civ.getName());
    }

    private void AddHistory(String s) {
        History.add(s);
    }

    public String Farm() {
        int food = MyFarm.Produce();
        Bank.AddFood(food);
        MyVillager.Gather(MyWood);
        MyHouse.AddResident(MyVillager);
        String msg = "Your farm made " + food + " food and your villager has " + MyVillager.getCarrying() + " wood";
        AddHistory(msg);
        return msg;
    }

    public String Train(String type) throws NotEnoughResourcesException {
        if (Army.IsFull()) {
            return "Your army is full (" + Army.CountUnits() + " units)";
        }
        if (!Bank.SpendFood(UNIT_FOOD_COST)) {
            throw new NotEnoughResourcesException("You need " + UNIT_FOOD_COST + " food to train a unit");
        }
        Unit soldier;
        if (type.equals("Cavalry")) {
            soldier = new Cavalry();
        } else if (type.equals("Defender")) {
            soldier = new DefendingUnit();
        } else {
            soldier = new Archer();
        }
        MyBarracks.Train(soldier);
        Army.AddUnit(soldier);
        String msg = "Trained a new " + type + ", army has " + Army.CountUnits() + " units";
        AddHistory(msg);
        return msg;
    }

    public String Attack() {
        IMove move = Army;
        move.Move(EnemyWall);
        IAttack[] attackers = {Army, MyTower};
        for (int i = 0; i < attackers.length; i++) {
            attackers[i].Attack(EnemyWall);
        }
        AttackingUnit enemy = new Cavalry();
        enemy.Attack(MyWall);
        String msg = "Your wall: " + MyWall.getHealth() + "   Enemy wall: " + EnemyWall.getHealth();
        if (EnemyWall.IsDestroyed()) {
            MyPlayer.setWins(MyPlayer.getWins() + 1);
            Civ.setWins(Civ.getWins() + 1);
            Bank.AddGold(WIN_GOLD);
            EnemyWall = new Vikings().BuildWall(9, 9);
            msg = msg + "\nYOU WIN! +" + WIN_GOLD + " gold";
        }
        if (MyWall.IsDestroyed()) {
            MyPlayer.setLosses(MyPlayer.getLosses() + 1);
            MyWall = Civ.BuildWall(5, 5);
            msg = msg + "\nYour wall broke! You lost this one, train more soldiers";
        }
        AddHistory(msg);
        return msg;
    }

    public String LevelUp() {
        ILevelUp[] all = {MyFarm, MyBarracks, MyTower, MyHouse, MyWall, MyPlayer};
        for (int i = 0; i < all.length; i++) {
            all[i].LevelUp();
        }
        String msg = "Everything leveled up! You are level " + MyPlayer.getLevel();
        AddHistory(msg);
        return msg;
    }

    public String Build(String type) throws NotEnoughResourcesException {
        int cost = HOUSE_GOLD_COST;
        if (type.equals("Wall")) {
            cost = WALL_GOLD_COST;
        }
        if (!Bank.SpendGold(cost)) {
            throw new NotEnoughResourcesException("You need " + cost + " gold to build a " + type);
        }
        Building b;
        if (type.equals("Wall")) {
            b = Civ.BuildWall(NextX, NextX);
        } else {
            b = Civ.BuildHouse(NextX, NextX);
        }
        if (NextX < 9) {
            NextX++;
        }
        Map.Place(b);
        MyPlayer.AddBuilding(b);
        String msg = "Built a " + type + ", you have " + MyPlayer.CountBuildings() + " buildings";
        AddHistory(msg);
        return msg;
    }

    public String BuyUpgrade(String type, String code) throws NotEnoughResourcesException {
        Upgrade item;
        IUpgradable target;
        if (type.equals("Attack")) {
            item = new AttackUpgrade(2, "Attack", 80, 5, 10, 1);
            target = FirstUnit("Archer");
        } else if (type.equals("Speed")) {
            item = new SpeedUpgrade(3, "Speed", 40, 5, 1, 1);
            target = FirstUnit("Cavalry");
        } else if (type.equals("Armor")) {
            item = new ArmorUpgrade(4, "Armor", 60, 5, 5, 1);
            target = FirstUnit("Defender");
        } else {
            item = new HealthUpgrade(1, "Health", 50, 5, 100, 1);
            target = MyTower;
        }
        if (target == null) {
            return "Train a unit first so you can use the " + type + " upgrade";
        }

        Invoice invoice = new Invoice(History.size(), MyPlayer.getName(), "11/12/2026");
        invoice.AddUpgrade(item);
        Voucher voucher = new Voucher(code, 10, "31/12/2026");
        IValidate check = voucher;
        if (check.IsValid() && voucher.getCode().equals("SAVE10")) {
            invoice.ApplyVoucher(voucher);
        }
        int price = (int) invoice.getTotal();
        if (Bank.getGold() < price) {
            throw new NotEnoughResourcesException("The " + type + " upgrade costs " + price + " gold, you have " + Bank.getGold());
        }
        Payment pay = new CashPayment(0, "11/12/2026", 1, Bank.getGold());
        if (!invoice.Pay(pay)) {
            return "Payment failed";
        }
        Bank.SpendGold(price);
        target.ApplyUpgrade(item);
        MyPlayer.BuyUpgrade(item);
        String msg = invoice.toString() + "\n" + pay.toString();
        AddHistory("Bought " + type + " upgrade for " + price + " gold");
        return msg;
    }

    // first unit of this type in the army (polymorphism with instanceof)
    private Unit FirstUnit(String type) {
        for (int i = 0; i < Army.CountUnits(); i++) {
            Unit u = Army.findUnit(i);
            if (type.equals("Archer") && u instanceof Archer) {
                return u;
            }
            if (type.equals("Cavalry") && u instanceof Cavalry) {
                return u;
            }
            if (type.equals("Defender") && u instanceof DefendingUnit) {
                return u;
            }
        }
        return null;
    }

    public String Save() {
        MyPlayer.setGold(Bank.getGold());
        GameSave save = new GameSave(MyPlayer.getName(), Civ.getName(), MyPlayer.getLevel(), MyPlayer.getWins(),
                MyPlayer.getLosses(), Bank.getGold(), Bank.getFood());
        if (BinaryFiles.SaveGame(save)) {
            AddHistory("Game saved");
            return "Game saved in " + BinaryFiles.FileName;
        }
        return "Could not save the game";
    }

    public String Load() {
        GameSave save = BinaryFiles.LoadGame(MyPlayer.getName());
        if (save == null) {
            return "You do not have a saved game yet";
        }
        MyPlayer.setLevel(save.Level);
        MyPlayer.setWins(save.Wins);
        MyPlayer.setLosses(save.Losses);
        MyPlayer.setGold(save.Gold);
        Civ.setWins(save.Wins);
        Bank.setGold(save.Gold);
        Bank.setFood(save.Food);
        AddHistory("Game loaded");
        return "Loaded: " + save.toString();
    }

    public String Report() {
        MyPlayer.setGold(Bank.getGold());
        IRank rank = MyPlayer;
        Report report = new Report("Report", "");
        report.Rank(rank);
        String text = report.toString() + "\n" + MyPlayer.getName() + ": wins " + MyPlayer.getWins()
                + ", losses " + MyPlayer.getLosses() + ", gold " + Bank.getGold() + "\n\nWhat you did:\n";
        for (int i = 0; i < History.size(); i++) {
            text = text + " - " + History.get(i) + "\n";
        }
        return text;
    }

    public int GetScore() {
        return MyPlayer.CalcScore();
    }

    public String GetStatus() {
        return "Food: " + Bank.getFood() + "   Gold: " + Bank.getGold() + "   Level: " + MyPlayer.getLevel()
                + "   Wins: " + MyPlayer.getWins() + "   Losses: " + MyPlayer.getLosses()
                + "   Units: " + Army.CountUnits() + "   Buildings: " + MyPlayer.CountBuildings();
    }

    // the numbers that the statistics chart draws
    public int[] GetStatistics() {
        int[] stats = {MyPlayer.getWins(), MyPlayer.getLosses(), MyPlayer.getLevel(), Army.CountUnits(),
            MyPlayer.CountBuildings(), Bank.getFood(), Bank.getGold()};
        return stats;
    }

    public static String[] GetStatisticNames() {
        String[] names = {"Wins", "Losses", "Level", "Units", "Buildings", "Food", "Gold"};
        return names;
    }

    public Player getPlayer() {
        return MyPlayer;
    }

    public Farm getFarm() {
        return MyFarm;
    }

    public ResourceBank getBank() {
        return Bank;
    }

    public Civilization getCiv() {
        return Civ;
    }

    public ArrayList<String> getHistory() {
        return History;
    }
}
