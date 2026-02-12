
import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)throws IOException {
            Scanner sc = new Scanner(System.in);
            {
        ApplicationManager manager = new ApplicationManager();

        try {
            FileWriter writer = new FileWriter("user.txt");

        writer.write("Mireille, 123423,k213l\n");
        writer.write("Kate, 123423,k3l13\n");
        writer.write("Mugabe, 786423,123");
        writer.close();
        System.out.println("written to the file");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

                    try {
                        manager.loadFromFile("user.txt");

                        Citizen c1 = new Citizen(12345, "Mireille","kel12");
                        Citizen c2 = new Citizen(67890, "Sibo","sn12");

                        Service birth = new BirthCertificate();
                        Service pass = new Passport();

                        ServiceApplication app1 = new ServiceApplication(c1, birth,"APPROVED");
                        ServiceApplication app2 = new ServiceApplication(c2, pass,"Pending");

                        manager.addApplication(app1);
                        manager.addApplication(app2);
                        manager.approveApplication(app1.getApplicationId());

                        manager.displayAll();

                        manager.saveToFile("applications.txt");
                        manager.generateRevenueReport("revenue.txt");

                    } catch (Exception e) {
                        System.out.println("Error: "+ e.getMessage());
                    }
    }
    }
}



