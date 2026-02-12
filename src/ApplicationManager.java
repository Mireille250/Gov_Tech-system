import java.io.*;
import java.util.*;
public class ApplicationManager {
    private Map<String, ServiceApplication> applications = new HashMap<>();

        public void addApplication(ServiceApplication app) {
            applications.put(app.getApplicationId(), app);
        }

        public ServiceApplication findApplication(String id)
                throws IOException {

            if (!applications.containsKey(id)) {
                throw new FileNotFoundException("Application not found.");
            }
            return applications.get(id);
        }

        public void approveApplication(String id)
                throws IOException {

            ServiceApplication app = findApplication(id);
            app.approve();
        }

        public void displayAll() {
            applications.values().forEach(System.out::println);
        }


        public double calculateTotalRevenue() {
            return applications.values().stream()
                    .filter(a -> a.getStatus() == "status")
                    .mapToDouble(a -> a.getService().getFee())
                    .sum();
        }

        public Map<String, Double> revenueByService() {
            Map<String, Double> revenue = new HashMap<>();

            for (ServiceApplication app : applications.values()) {
                if (app.getStatus() == "status") {
                    String type = app.getService().getServiceType();
                    revenue.put(type,
                            revenue.getOrDefault(type, 0.0) + app.getService().getFee());
                }
            }
            return revenue;
        }


        public void saveToFile(String filename) throws IOException {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
            for (ServiceApplication app : applications.values()) {
                writer.write(app.toString());
                writer.newLine();
            }
            writer.close();
        }


        public void loadFromFile(String filename) throws IOException {
            File file = new File(filename);
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                Citizen citizen = new Citizen(12342, "Mireille","kel22");
                Service service;
                if (parts[3].equals("BIRTH_CERTIFICATE")) {
                    service = new BirthCertificate();
                } else {
                    service = new Passport();
                }

                ServiceApplication app =
                        new ServiceApplication(citizen, service,"status");

                applications.put(app.getApplicationId(), app);
            }
            reader.close();
        }


        public void generateRevenueReport(String filename) throws IOException {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filename));

            writer.write("GOVTECH REVENUE REPORT \n");
            writer.write("Total Revenue: " + calculateTotalRevenue() + "\n");

            for (Map.Entry<String, Double> entry : revenueByService().entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue() + "\n");
            }

            writer.close();
        }
    }


