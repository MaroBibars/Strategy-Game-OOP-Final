/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MidtermOOP;
 
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
 
/**
 *
 * @author All Group Members 
 */
public class Midterm_OOP {

    // rewrites the whole file with all users (used after insert, update, delete)
    public static void SaveUsers(ArrayList<String> users) {
        try {
            PrintWriter out = new PrintWriter(new File("users.txt"));
            for (int i = 0; i < users.size(); i++) {
                out.println(users.get(i));
            }
            out.close();
        } catch (Exception e) {
            System.out.println("Cannot save the file");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        ArrayList<String> users = new ArrayList<String>();
        try {
            Scanner file = new Scanner(new File("users.txt"));
            while (file.hasNextLine()) {
                users.add(file.nextLine());
            }
            file.close();
        } catch (Exception e) {
            users.add("Kenzy,1234");
            SaveUsers(users);
        }
 
       
        Player player = null;
        String name = "";
        while (player == null) {
            System.out.println("\n1) Register  2) Login  3) Admin");
            String start = input.nextLine();
            System.out.print("Name: ");
            name = input.nextLine();
            System.out.print("Password: ");
            String password = input.nextLine();
 
            
            if (start.equals("1")) {
                users.add(name + "," + password);
                // append the new user to the end of the file (true = append, does not erase)
                try {
                    PrintWriter add = new PrintWriter(new FileOutputStream("users.txt", true));
                    add.println(name + "," + password);
                    add.close();
                } catch (Exception e) {
                    System.out.println("Cannot save the file");
                }
                System.out.println("Registered! Now login.");
            }
 
            
            if (start.equals("2")) {
                if (users.contains(name + "," + password)) {
                    player = new Player(name, name + "@game.com", password);
                    player.Login(name + "@game.com", password);
                    System.out.println("Welcome " + name + "!");
                } else {
                    System.out.println("Wrong name or password");
                }
            }
 
            
            if (start.equals("3")) {
                Person admin = new Admin("Admin", "Admin@game.com", "admin", 1);
                if (admin.Login(name + "@game.com", password)) {
                    System.out.println(users);
                    System.out.println("1) Insert  2) Update  3) Delete");
                    String a = input.nextLine();
                    System.out.print("User (name,password): ");
                    String user = input.nextLine();
                    if (a.equals("1")) {
                        users.add(0, user);
                    }
                    if (a.equals("2") && users.contains(user)) {
                        System.out.print("New (name,password): ");
                        users.set(users.indexOf(user), input.nextLine());
                    }
                    if (a.equals("3")) {
                        users.remove(user);
                    }
                    SaveUsers(users);
                    System.out.println(users);
                    admin.Logout();
                } else {
                    System.out.println("You are not the admin");
                }
            }
        }
 
        
        System.out.println("\n1) Egyptians  2) Romans  3) Vikings");
        String c = input.nextLine();
        Civilization civ = new Egyptians();
        if (c.equals("2")) {
            civ = new Romans();
        }
        if (c.equals("3")) {
            civ = new Vikings();
        }
        player.ChooseCiv(civ);
        System.out.println(civ);
 
        
        Farm farm = new Farm(1, 1);
        Barracks barracks = new Barracks(2, 2);
        Tower tower = new Tower(3, 3);
        House house = civ.BuildHouse(4, 4);
        Wall wall = civ.BuildWall(5, 5);
        GameMap map = new GameMap("Valley", "Desert", "Easy", 10, 10);
        Building[] town = {farm, barracks, tower, house, wall};
        for (int i = 0; i < town.length; i++) {
            Entity e = town[i];
            map.Place(e);
            player.AddBuilding(town[i]);
        }
 
        
        Inventory bag = new Inventory(10);
        Food food = new Food(100, 1000, 5);
        Wood wood = new Wood(100, 1000, "Oak");
        Stone stone = new Stone(100, 1000, 3);
        Resource[] resources = {food, wood, stone};
        for (int i = 0; i < resources.length; i++) {
            bag.AddResource(resources[i]);
        }
        player.setInventory(bag);
 
        
        
        Villager villager = new Villager();
        Archer archer = new Archer();
        Cavalry cavalry = new Cavalry();
        DefendingUnit guard = new DefendingUnit();
        UnitGroup army = new UnitGroup("Army", 5);
        player.AddGroup(army);
 
        
        Wall enemyWall = new Vikings().BuildWall(9, 9);
        String choice = "";
        while (!choice.equals("0")) {
            System.out.println("\n1) Farm  2) Train  3) Attack  4) Level up  5) Shop  6) Trade  7) Report  8) Build  0) Logout");
            choice = input.nextLine();
 
        

            if (choice.equals("1")) {
                System.out.println("Your farm made " + farm.Produce() + " food");
                villager.Gather(wood);
                house.AddResident(villager);
                System.out.println("Your villager has " + villager.getCarrying() + " wood");
            }
 
 
            if (choice.equals("2")) {
                System.out.println("1) Archer  2) Cavalry  3) Defender");
                String t = input.nextLine();
                Unit soldier = archer;
                if (t.equals("2")) {
                    soldier = cavalry;
                }
                if (t.equals("3")) {
                    soldier = guard;
                }
                barracks.Train(soldier);
                army.AddUnit(soldier);
                System.out.println("Trained: " + soldier);
            }
 
 
            if (choice.equals("3")) {
                IMove move = army;
                move.Move(enemyWall);
                IAttack[] attackers = {army, tower};
                for (int i = 0; i < attackers.length; i++) {
                    attackers[i].Attack(enemyWall);
                }
                AttackingUnit enemy = new Cavalry();
                enemy.Attack(wall);
                System.out.println("Your wall: " + wall.getHealth() + "   Enemy wall: " + enemyWall.getHealth());
                if (enemyWall.IsDestroyed()) {
                    Team team = new Team("Red", "Red", 1);
                    Match match = new Match(1, map);
                    match.AddTeam(team);
                    IJoin join = match;
                    join.Join(player);
                    IDefeat defeat = team;
                    if (!defeat.IsDefeated()) {
                        System.out.println("YOU WIN!");
                        player.setWins(player.getWins() + 1);
                    }
                    enemyWall = new Vikings().BuildWall(9, 9);
                }
                if (wall.IsDestroyed()) {
                    System.out.println("Your wall broke! You lost. Train soldiers and try again.");
                    wall = civ.BuildWall(5, 5);
                }
            }
 
 
            if (choice.equals("4")) {
                ILevelUp[] all = {farm, barracks, tower, house, wall};
                for (int i = 0; i < all.length; i++) {
                    all[i].LevelUp();
                }
                System.out.println("Everything leveled up! " + tower);
            }
            
            if (choice.equals("5")) {
                System.out.println("1) Health  2) Attack  3) Speed  4) Armor");
                String u = input.nextLine();
                Upgrade item = new HealthUpgrade(1, "Health", 50, 5, 100, 1);
                IUpgradable target = tower;
                if (u.equals("2")) {
                    item = new AttackUpgrade(2, "Attack", 80, 5, 10, 1);
                    target = archer;
                }
                if (u.equals("3")) {
                    item = new SpeedUpgrade(3, "Speed", 40, 5, 1, 1);
                    target = cavalry;
                }
                if (u.equals("4")) {
                    item = new ArmorUpgrade(4, "Armor", 60, 5, 5, 1);
                    target = guard;
                }
                Invoice invoice = new Invoice(1, name, "02/11/2026");
                invoice.AddUpgrade(item);
                System.out.print("Voucher code (SAVE10): ");
                Voucher voucher = new Voucher(input.nextLine(), 10, "31/12/2026");
                IValidate check = voucher;
                if (check.IsValid() && voucher.getCode().equals("SAVE10")) {
                    invoice.ApplyVoucher(voucher);
                }
                System.out.println("1) Cash  2) Visa");
                Payment pay = new CashPayment(0, "02/11/2026", 1, 100);
                if (input.nextLine().equals("2")) {
                    pay = new VisaPayment(0, "02/11/2026", "1234567812345678", name, "12/28");
                }
                if (invoice.Pay(pay)) {
                    target.ApplyUpgrade(item);
                    System.out.println(invoice);
                    System.out.println(pay);
                }
            }
 
            
            if (choice.equals("6")) {
                Player friend = new Player("Friend", "friend@game.com", "0000");
                player.setGold(100);
                TradeOffer trade = new TradeOffer(name, "Friend", "Gold", "Wood", 30);
                player.SendTrade(trade);
                friend.AcceptTrade(trade);
                System.out.println(trade);
            }
 
            
            if (choice.equals("7")) {
                IRank rank = player;
                Report report = new Report("Report", "");
                report.Rank(rank);
                Leaderboard board = new Leaderboard("Top", 10);
                board.AddPlayer(player);
                System.out.println(report);
                System.out.println(name + ": wins " + player.getWins() + ", gold " + player.getGold());
            }


            if (choice.equals("8")) {
                System.out.println("1) House  2) Wall");
                String b = input.nextLine();
                Building newBuilding = civ.BuildHouse(6, 6);
                if (b.equals("2")) {
                    newBuilding = civ.BuildWall(7, 7);
                }
                map.Place(newBuilding);
                player.AddBuilding(newBuilding);
                System.out.println("Built: " + newBuilding);
                System.out.println("You have " + player.CountBuildings() + " buildings");
            }
        }
 
        
        player.Logout();
        SaveUsers(users);
        System.out.println("Logged out. Bye " + name + "!");
    }
}