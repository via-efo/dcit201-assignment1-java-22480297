
    public class Trotro extends Vehicle {

        private String route;

        // Constructor
        public Trotro(String registrationNumber, int capacity, double baseFare, String route) {

            super(registrationNumber, capacity, baseFare);

            this.route = route;
        }

        // Calculate fare
        @Override
        public double calculateFare(double km) {

            return baseFare + 0.80 * km;
        }

        // Get details
        @Override
        public String getDetails() {

            return super.getDetails() + " | Route: " + route;
        }
    }
