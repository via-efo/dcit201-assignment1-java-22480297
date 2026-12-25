public class HourlyEmployee extends Employee{
        private double hourlyRate;
        private double hoursWorked;

        public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {

            super(name, staffId, 0);

            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        public double calculatePay() {

            double pay;

            if (hoursWorked <= 160) {
                pay = hoursWorked * hourlyRate;
            } else {
                pay = (160 * hourlyRate)
                        + ((hoursWorked - 160) * hourlyRate * 1.5);
            }

            return pay;
        }

        @Override
        public String getRole() {
            return "Hourly";
        }

        // Get hours worked
        public double getHoursWorked() {
            return hoursWorked;
        }
    }
    
