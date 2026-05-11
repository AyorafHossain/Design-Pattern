public interface ICommand {
    public void execute();
}

class ToggleSwitch implements ICommand {
    private AirCondition ac;

    public ToggleSwitch (AirCondition ac) {
        this.ac = ac;
    }

    public void execute() {
        this.ac.toggleSwitch();
    }
}

class TemparatureUp implements ICommand {
    private AirCondition ac;

    public TemparatureUp (AirCondition ac) {
        this.ac = ac;
    }

    public void execute () {
        this.ac.temparatureIncrease();
    }
}

class TemparatureDown implements ICommand {
    private AirCondition ac;

    public TemparatureDown (AirCondition ac) {
        this.ac = ac;
    }

    public void execute () {
        this.ac.temparatureDecrease();
    }
}

class ChangeMode implements ICommand {
    private AirCondition ac;

    public ChangeMode (AirCondition ac) {
        this.ac = ac;
    }

    public void execute () {
        this.ac.changeMode();
    }
}