
/**
 * The Battle class is the rules and progress of the battle.
 * it allows the fighters to take turns and have an actual battle.
 *
 * @Joey Vitatoe
 * @9/12/25
 */
public class Battle
{
    /**
     * declares the variables attacker and defender
     */
    private Fighter attacker;
    private Fighter defender;
    private int numRounds;
    /**
     * parameterized constructor that initializes the variables of attacker and defender.
     * they are set to initAttacker and initDefender which are the parameters that give the variables their inital value.
     */
    public Battle(Fighter initAttacker, Fighter initDefender){
        attacker = initAttacker;
        defender = initDefender;
        numRounds = 0;
    }
    public Fighter getAttacker(){
        return attacker;
    }
    public Fighter getDefender(){
        return defender;
    }
    public int getNumRounds(){
        return numRounds;
    }
    /**
     * creates the take turn method which calls two methods from the Fighter class.
     * the amount of damage dealt is called as well as then translating that number into the total damage taken
     * this is done through dealDamage and takeDamage.
     */
    public void takeTurn(){
        int amount = attacker.dealDamage();
        defender.takeDamage(amount);
        numRounds = numRounds + 1; 
        }
    public void swapFighters(){
        Fighter up = attacker;
        attacker = defender;
        defender = up;
    }
    public void printRoundUpdate(){
        System.out.println("round" + " " + numRounds);
        System.out.println(attacker.getName() + ":" + " " + attacker.getHealthPoints() + " " + defender.getName() + ":" + " " + defender.getHealthPoints());
    }
}
