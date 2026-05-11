public class Main {
    public static void main(String[] args) {
        AirTrafficControl atc = new AirTrafficControl();
        Airplane a = new CommercialAirplane("SV 803", atc);
        Airplane b = new CommercialAirplane("SV 809", atc);

//        a.requestTakeoff();
//        a.requestLanding();
//        b.requestTakeoff();

    }
}