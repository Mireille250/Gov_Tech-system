
public class Citizen  {

    private int nationalId;
    private String name;
    private String password;

    public Citizen(int nationalId, String name,String password) {
        this.nationalId = nationalId;
        this.name = name;
        this.password = password;
    }

    public int getNationalId() {
        return nationalId;
    }

    public String getName() {
        return name;
    }
    public String getPassword(){
        return password;
    }
    @Override
    public String toString(){
        return nationalId+name+""+password+"";
    }
}

