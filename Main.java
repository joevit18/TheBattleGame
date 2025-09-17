
/**
 * @Joey Vitatoe
 * 9/12/252
 * this is the main class, which is the center of this project and where other classes get called to.
 * 
 */
public class Main
{
    /**
     * this part of the code calls the constructor from the Fighter class while also creating a new fighter to battle against the other.
     * the parameters within the player2 object are the name, healthpoints, and attackdamage of the fighter created in this class.
     * player 1 is the fighter created within the Fighter class and called here.
     * similarly, b is the battle created by calling the Battle class, with f1 and f2 included in the parameters so they are whats put into the battle.
     * finally it calls back to takeTurn which is part of the Battle class and proceeds with dealing damage and showing healthpoints.
     */
    public static void main(String[] args) {
        Fighter f1 = new Fighter();
        Fighter f2 = new Fighter("Joe the Great", 100, 30, 15);
        Battle b = new Battle(f1, f2);
        b.printStartInfo();
        b.printRoundUpdate();
        b.takeTurn();
        b.swapFighters();
        b.printRoundUpdate();
        b.takeTurn();
        b.swapFighters();
        b.printRoundUpdate();
        b.takeTurn();
        b.swapFighters();
        b.printRoundUpdate();
        b.takeTurn();
        b.swapFighters();
        b.printEndInfo();
    }
}
