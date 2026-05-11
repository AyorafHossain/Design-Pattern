//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AirCondition ac1 = new AirCondition("Arif");
        Remote remote = new Remote();

        remote.setCommand(new ToggleSwitch(ac1));
        remote.setCommand(new TemparatureDown(ac1));
        remote.setCommand(new TemparatureDown(ac1));
        remote.setCommand(new TemparatureDown(ac1));

        remote.pressButton();
    }
}