import java.util.Scanner;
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
     * declares the variables attacker,defender, numRounds, scan, and battleOver
     */
    private Fighter attacker;
    private Fighter defender;
    private int numRounds;
    private Scanner scan;
    private boolean battleOver;
    /**
     * parameterized constructor that initializes the variables of attacker and defender.
     * they are set to initAttacker and initDefender which are the parameters that give the variables their inital value.
     * also includes initializations for numRounds, battleOver and scan
     */
    public Battle(Fighter initAttacker, Fighter initDefender){
        attacker = initAttacker;
        defender = initDefender;
        numRounds = 0;
        battleOver = false;
        scan = new Scanner(System.in);
    }
    /**
     * lines 35,38,41,and 44 are getters that get the values of the instance variables except for scanner.
     */
    public Fighter getAttacker(){
        return attacker;
    }
    public Fighter getDefender(){
        return defender;
    }
    public int getNumRounds(){
        return numRounds;
    }
    public boolean getBattleOver(){
        return battleOver;
    }
    /**
     * creates the take turn method which calls two methods from the Fighter class.
     * the amount of damage dealt is called as well as then translating that number into the total damage taken
     * this is done through dealDamage and takeDamage.
     * includes an if statement to check if the defenders health is at 0 or less after the attack which would end the fight.
     * there are other choices such as healing which returns healthpoints and an option for any other input the user could put in.
     * finally it adds another round so the round count progresses after the turn.
     */
    public void takeTurn(){
        System.out.println(attacker.getName() +" would you like to attack or heal?");
        String choice = scan.nextLine();
        if(choice.equals("attack")){
            int amount = attacker.dealDamage();
            defender.takeDamage(amount);
            if(defender.getHealthPoints() <= 0 ){
                battleOver = true;
            }
        }
        else if(choice.equals("heal")){
            attacker.heal();
        }
        else{
            System.out.println(attacker.getName() + " lost their turn because they cant spell :/");
        }
        numRounds = numRounds + 1; 
        }
        /**
         * method that performs a swap between the fighters with each turn so the attacker switches to defense and back to attack.
         */
    public void swapFighters(){
        Fighter up = attacker;
        attacker = defender;
        defender = up;
    }
    /**
     * prints the round number as well as the health and name of the attacker and defender during the round.
     */
    public void printRoundUpdate(){
        System.out.println("round" + " " + numRounds);
        System.out.println(attacker.getName() + ":" + " " + attacker.getHealthPoints() + " " + defender.getName() + ":" + " " + defender.getHealthPoints());
    }
    /**
     * this method prints the info at the beginning of the battle such as anouncing it and giving the stats of each (the name, health,attack, and healing)
     */
    public void printStartInfo(){
        System.out.println("Welcome to the glorious battle between " + attacker.getName() + " and " + defender.getName() + "!");
        System.out.println(attacker);
        System.out.println(defender);
    }
    /**
     * prints the information at the end of the battle by listing healthpoints and stating who wins the battle
     */
    public void printEndInfo(){
        System.out.println("Battle over!");
        System.out.println(attacker.getName() + " has " + attacker.getHealthPoints() + " healthpoints left.");
        System.out.println(defender.getName() + " has " + defender.getHealthPoints() + " healthpoints left.");
        if(attacker.getHealthPoints() > defender.getHealthPoints()){
            System.out.println(attacker.getName() + " Wins!");
        }
        else{
            System.out.println(defender.getName() + " Wins!");
        }
    }
}
