import java.util.ArrayList;
import java.util.List;

public class Game {

    private Player player;
    private List<PlayerMemonto> history = new ArrayList<>();

    public Game(Player player) {
        this.player = player;
    }

    // SAVE CHECKPOINT
    public void saveMemento() {
        history.add(player.save());
    }

    // RESTORE LAST CHECKPOINT
    public void restoreLast() {
        if (!history.isEmpty()) {
            PlayerMemonto memento = history.get(history.size() - 1);
            player.restore(memento);
        }
    }
}