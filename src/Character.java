import java.util.ArrayList;
import java.util.Random;

public class Character {
    Random rand = new Random();
    private String name;
    private int hp;
    private int attack;
    private ArrayList<String> inventory;


    public Character(String name) {
        this.name = name;
        inventory = new ArrayList<>();
    }

    public void generateStats() {
        hp = rand.nextInt(50,101);
        attack =  rand.nextInt(5,20);
    }

    public void addItem(String item) {
        inventory.add(item);
    }


    public void removeItem(int index) {
        if (index >= 0 && index < inventory.size()) {
            inventory.remove(index);
            System.out.println("Předmět byl odstraněn.");
        } else {
            System.out.println("Chyba: Předmět na indexu " + index + " neexistuje!");
        }
    }

    public void printInfo() {
        System.out.println("Name: " + name + " Hp: " + hp + " Attack: " + attack);
        for (int  i = 0; i < inventory.size(); i++) {
            System.out.println(i + "." + inventory.get(i));
        }
    }

    public int getHp() {
        return hp;
    }
    public String getName(){
        return name;
    }
    public int getAttack(){
        return attack;
    }
    public ArrayList<String> getInventory(){
        return inventory;
    }
    public void setHp(int hp){
        this.hp = hp;
    }
}