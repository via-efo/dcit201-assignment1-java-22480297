public class IntercityBus extends Vehicle{
        private String company;

        // Constructor
        public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {

            super(registrationNumber, capacity, baseFare);

            this.company = company;
        }

        // Get company
        public String getCompany() {
            return company;
        }

        // Get details
        @Override
        public String getDetails() {

            return super.getDetails() + " | Company: " + company;
        }
    }
    
