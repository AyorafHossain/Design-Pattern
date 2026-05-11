import java.util.ArrayList;
import java.util.List;

public class Player {

    private String name;
    private int score;
    private List<String> objectives = new ArrayList<>();
    private int health;
    private Weapon weapon;
    private String location;

    public Player(String name) {
        this.name = name;
        this.health = 100;
        this.score = 0;
        this.weapon = Weapon.NONE;
        this.location = "Start";
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void addObjective(String obj) {
        objectives.add(obj);
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getName() {
        return name;
    }
    public int getScore() {
        return score;
    }
    public List<String> getObjectives() {
        return objectives;
    }
    public int getHealth() {
        return health;
    }
    public Weapon getWeapon() {
        return weapon;
    }
    public String getLocation() {
        return location;
    }

    // SAVE STATE
    public PlayerMemonto save() {
        return new PlayerMemonto(
                name,
                score,
                new ArrayList<>(objectives),
                health,
                weapon,
                location
        );
    }

    // RESTORE STATE
    public void restore(PlayerMemonto memento) {
        this.name = memento.getName();
        this.score = memento.getScore();
        this.objectives = new ArrayList<>(memento.getObjectives());
        this.health = memento.getHealth();
        this.weapon = memento.getWeapon();
        this.location = memento.getLocation();
    }

    public void showState() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Health: " + health);
        System.out.println("Weapon: " + weapon);
        System.out.println("Location: " + location);
        System.out.println("Objectives: " + objectives);
    }
}