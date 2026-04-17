import java.util.*;

public class Game {

    Scanner sc = new Scanner(System.in);

    public void start() throws InterruptedException {
        System.out.println("Program začal.");
        System.out.println("Zadej jméno:");
        String name;
        String input = sc.nextLine();
        name = input.trim();
        if (!name.isEmpty()) {
            name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        }

        Character player = new Character(name);

        player.generateStats();

        for (int i = 0;i < 3;i++){
            player.addItem("item"+i);
        }

        int choice;
        System.out.println();

        do {
            System.out.println("-------------------------------------------------------------------");
            System.out.println("1 - vypiš postavu");
            System.out.println("2 - souboj");
            System.out.println("3 - přidej item");
            System.out.println("4 - odeber item");
            System.out.println("5 - konec");
            System.out.println("-------------------------------------------------------------------");
            System.out.println("Volba: ");
            choice = sc.nextInt();

            if (choice == 1) {
                player.printInfo();
            }

            if (choice == 2) {
                Character enemy = new Character("monstrum");
                enemy.generateStats();
                fight(player,enemy);
            }

            if (choice == 3) {
                System.out.println("Zadej název itemu:");
                sc.nextLine();
                String newItem = sc.nextLine();
                player.addItem(newItem);
                System.out.println("Item přidán.");
            }

            if (choice == 4) {
                System.out.println("Zadej pozici (index) itemu k odebrání:");
                int index = sc.nextInt();
                player.removeItem(index);
                System.out.println("Item odebrán.");
            }

            System.out.println();
        } while (choice != 5);
        System.out.println("Program skončil.");
    }
    public void fight(Character a, Character b) throws InterruptedException {
        Random rand = new Random();
        int poradi = 1;
        System.out.println("Souboj začíná!");

        while (a.getHp() > 0 && b.getHp() > 0) {
            if(poradi == 1){
                for(int i = 0;i < a.getInventory().size();i++){
                    if (a.getInventory().get(i).equalsIgnoreCase("lektvar")){
                        a.setHp(a.getHp() + 5);
                    }
                }
                System.out.println(a.getName() + " útočí na " + b.getName());
                int damage = a.getAttack();
                if (rand.nextInt(100) < 20) {
                    damage *= 3;
                    System.out.println("!!! KRITICKÝ ZÁSAH !!!");
                }
                b.setHp(b.getHp() - damage);
                System.out.println(a.getName() + " udelil " + a.getAttack() + " poskozeni ");
                System.out.println(b.getName() + " ma " + b.getHp() + " zivotu");
                Thread.sleep(1000);
                poradi = 2;
            }else{
                for(int i = 0;i < b.getInventory().size();i++){
                    if (b.getInventory().get(i).equalsIgnoreCase("lektvar")){
                        b.setHp(a.getHp() + 5);
                    }
                }
                System.out.println(b.getName() + " útočí na " + a.getName());
                int damage = b.getAttack();
                if (rand.nextInt(100) < 20) {
                    damage *= 3;
                    System.out.println("!!! KRITICKÝ ZÁSAH !!!");
                }
                a.setHp(a.getHp() - damage);
                System.out.println(b.getName() + " udelil " + b.getAttack() + " poskozeni ");
                System.out.println(a.getName() + " ma " + a.getHp() + " zivotu");
                Thread.sleep(1000);
                poradi = 1;
            }
        }
        if (a.getHp() > 0) {
            System.out.println(a.getName() + " Vyhral");
        }else{
            System.out.println(b.getName() + " Vyhral");
        }
    }
}