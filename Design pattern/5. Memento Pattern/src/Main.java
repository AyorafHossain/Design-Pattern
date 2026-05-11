public class Main {
    public static void main(String[] args) {

        Player player = new Player("Siyam");
        Game game = new Game(player);

        // Stage 1
        player.setLocation("Stage 1");
        player.setScore(10);
        player.setWeapon(Weapon.KNIFE);
        player.addObjective("Find key");

        game.saveMemento();

        // Stage 2
        player.setLocation("Stage 2");
        player.setScore(30);
        player.setWeapon(Weapon.SWORD);
        player.addObjective("Defeat guard");

        game.saveMemento();

        // Stage 3
        player.setLocation("Stage 3 - Boss Fight");
        player.setHealth(20);

        System.out.println("💀 Player Died!");

        // Restore last checkpoint
        game.restoreLast();

        System.out.println("\n🔄 After Respawn:");
        player.showState();
    }
}