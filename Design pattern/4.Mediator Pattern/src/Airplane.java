public interface Airplane {
    void requestTakeoff();
    void requestLanding();
    void notify(String msg);
}

class CommercialAirplane implements Airplane {
    private String name;
    private AirTrafficControl atc;

    public CommercialAirplane(String name, AirTrafficControl atc) {
        this.name = name;
        this.atc = atc;
    }

    public void changeATC (AirTrafficControl newATC) {
        this.atc = newATC;
    }

    public void requestTakeoff() {
        if (atc.receiveTakeoffRequest(this)) {
            System.out.println(this + " has been successfully taken off.");
        }
        else {
            System.out.println(this + ": Take off request declined.");
        }
    }

    public void requestLanding() {
        if (atc.receiveLandingRequest(this)) {
            System.out.println(this + ": Landing permission has been received.");
        }
        else {
            System.out.println(this + ": Flying for new request.");
        }
    }

    public void notify(String msg) {
        System.out.println(this + ": " + msg);
    }

    public String toString() {
        return this.name;
    }
}
