public class AirTrafficControl {

    public boolean receiveTakeoffRequest(Airplane plane) {
        boolean no_security_threat = true;
        //Logic
        if (no_security_threat) {
            System.out.println("Take off request permitted.");
            return true;
        }
        return false;
    }

    public boolean receiveLandingRequest(Airplane plane) {
        boolean vacant_runway = true;
        //Logic
        if (vacant_runway) {
            System.out.println("Landing request accepted.");
            return true;
        }
        return false;
    }
}
