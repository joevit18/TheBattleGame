import java.util.Random;
/**
 * The Fighter class is used to give the interactions of the fighters. 
 * its where attack is calculated and damage is found and given to each fighter along with healing
 *
 * @Joey Vitatoe
 * @9/12/25
 */
public class Fighter
{
    /**
     * initializes the variables of name, healthPoints, attackDamage, healAmount, and creates a variable meant for random values named rng.
     */
    private String name;
    private int healthPoints;
    private int attackDamage;
    private Random rng;
    private int healAmount;
    /** 
     * constructor to create a fighter using the three instance variables along with initializing rng
     */
    public Fighter(){
        name = "Jonah the Bear Slayer";
        healthPoints = 100;
        attackDamage = 30;
        rng = new Random();
        healAmount = 15;
    }
    /**
     * parameterized constructor that initializes each variable to an initial value.
     * initial based off the parameters of initName, initHealthPoint, initHealAmount, and initAttackDamage.
     */
    public Fighter(String initName, int initHealthPoint, int initAttackDamage, int initHealAmount){
        name = initName;
        healthPoints = initHealthPoint;
        attackDamage = initAttackDamage;
        rng = new Random();
        healAmount = initHealAmount;
        }
    /**
     * getter to get the value of the name variable and return it.
     * this would return "jonah the bear slayer".
     */
    public String getName(){
        return name;
    }
    /**
     * getter that gets the value of the healthPoints variable
     * in this case it would return 100 
     */
    public int getHealthPoints(){
        return healthPoints;
    }
    /**
     * getter that gets the attackDamage variable.
     * returns 30
     */
    public int getAttackDamage(){
        return attackDamage;
    }
    /** 
     * geter to find the healAmount 
     */
    public int getHealAmount(){
        return healAmount;
    }
    /**
     * this method shows the damage dealt by the attacker.
     * it uses the variables of name and attackDamage to do this
     * it would print: "jonah the bear slayer deals 30 damage".
     */
    public int dealDamage(){
        int Damage = rng.nextInt(attackDamage)+1;
        System.out.println(name+ " " +"deals " +Damage+ " "+ "damage. ");
        return Damage;
    }
    /**
     * method that shows the damage received by the defender.
     * once again this includes the name variable, but also creates a new one.
     * damage is a variable found by deducting the amount of damage from the total healthpoints.
     * this is what the line healthPoints - amount achieves.
     * in this case it then prints out the line "jonah the bear slayer was attacked! now has 70 health"
     */
    public void takeDamage(int amount){
        healthPoints = healthPoints - amount;
        System.out.println(name+ " "+ "was attacked! Now has " +healthPoints+ " "+ "health. ");
    }
    /**
     * creates a method for healing. this uses the randomized heal amount to add healthpoints to whatever the value of healthpoints was at the beginning of the turn.
     */
    public void heal(){
        int healing = rng.nextInt(healAmount) + 1;
        healthPoints = healthPoints + healing;
        System.out.println(name + " healed. Now has " + healthPoints + " health. ");
    }
    /**
     * creates a method to form a statement on the fighters stats, used for the starting info method
     */
    public String toString(){
        return name + " has " + healthPoints + " health points, Can deal " + attackDamage + " damage, and can heal " + healAmount;
    }
}
