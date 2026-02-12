public class BirthCertificate extends Service{
    public BirthCertificate() {
        super("Birth Certificate", 500);
    }

    @Override
    public void process() {

    }

    @Override
    public String getServiceType() {
        return "Birth certificate";
    }
}
