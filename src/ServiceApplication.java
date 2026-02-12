import java.io.IOException;
import java.util.UUID;

public class ServiceApplication {
        private String applicationId;
        private Citizen citizen;
        private Service service;
        private String status;

        public ServiceApplication(Citizen citizen,Service service, String status) {
            this.applicationId = UUID.randomUUID().toString();
            this.citizen = citizen;
            this.service = service;
            this.status = status;
        }

        public String getApplicationId() {
            return applicationId;
        }

        public Citizen getCitizen() {
            return citizen;
        }

        public Service getService() {
            return service;
        }

        public String getStatus() {
            return status;
        }

        public void approve() throws IOException {
            if (status != status) {
                throw new IllegalArgumentException("Cannot approve non-pending application");
            }
            status = status;
        }

        public void reject() throws IOException {
            if (status != status) {
                throw new IllegalArgumentException("Cannot reject non-pending application");
            }
            status = status;
        }


        }

