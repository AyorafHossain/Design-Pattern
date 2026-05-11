public class AirCondition {
    private String name;
    public boolean isOn;
    public int temparature;
    public Mode mode;

    public AirCondition (String name) {
        this.isOn = false;
        this.temparature = 25;
        this.mode = Mode.Auto;
        this.name = name;
    }

    public void toggleSwitch () {
        if (this.isOn) {
            System.out.println("Turn off the AC : " + this);
            this.isOn = false;
        }
        else {
            System.out.println("Turn on the AC : " + this);
            this.isOn = true;
        }
    }

    public void temparatureIncrease () {
        if (!this.isOn) return ;
        System.out.print("Temparature increases from " + temparature + " to ");
        if (this.temparature < 30) {
            this.temparature++;
        }
        System.out.println(temparature + " : " + this);
    }

    public void temparatureDecrease () {
        if (!this.isOn) return ;

        System.out.print("Temparature decreases from " + temparature + " to ");
        if (this.temparature > 18) {
            this.temparature--;
        }
        System.out.println(temparature + " : " + this);
    }

    public void changeMode () {
        if (!this.isOn) return ;

        if (this.mode == Mode.Auto) this.mode = Mode.Cool;
        else if (this.mode == Mode.Cool) this.mode = Mode.Dry;
        else if (this.mode == Mode.Dry) this.mode = Mode.Fan;
        else this.mode = Mode.Auto;
    }

    public String toString () {
        return this.name;
    }
}

enum Mode {Cool, Dry, Fan, Auto};