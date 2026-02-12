public class Passport extends Service {
    public Passport() {
        super("Passport",1000);
    }

    @Override
    public void process() {
        System.out.println("processing Passport");
    }

    @Override
    public String getServiceType() {
        return "Passport";
    }
}
