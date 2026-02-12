public abstract class Service {
    private String name;
    private double fee;

    public Service(String name,double fee){
        this.name = name;
        this.fee = fee;

    }

    public abstract void process();


        public String getName(){
            return name;
        }
        public double getFee(){
            return fee;
        }
    public abstract String getServiceType();
}


