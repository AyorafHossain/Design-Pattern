import java.util.ArrayList;

public class Remote {
    private ArrayList<ICommand> com;
//    private ICommand com;

    public Remote () {
        this.com = new ArrayList<ICommand> ();
    }

    public void setCommand(ICommand command) {
        this.com.add(command);
    }

    public void pressButton() {
        for (ICommand i: com) {
            i.execute();
        }
        com.clear();
    }
}
