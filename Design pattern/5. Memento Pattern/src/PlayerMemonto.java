import java.util.List;

public class PlayerMemonto {

    private String name;
    private int score;
    private List<String> objectives;
    private int health;
    private Weapon weapon;
    private String location;

    public PlayerMemonto(String name, int score, List<String> objectives,
                         int health, Weapon weapon, String location) {

        this.name = name;
        this.score = score;
        this.objectives = objectives;
        this.health = health;
        this.weapon = weapon;
        this.location = location;
    }

    public String getName() { return name; }
    public int getScore() { return score; }
    public List<String> getObjectives() { return objectives; }
    public int getHealth() { return health; }
    public Weapon getWeapon() { return weapon; }
    public String getLocation() { return location; }
}