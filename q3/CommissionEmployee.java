public class CommissionEmployee extends Employee{
        private double salesTotal;
        private double commissionRate;

        // Constructor
        public CommissionEmployee(String name, String staffId, double baseSalary,
                                  double salesTotal, double commissionRate) {

            super(name, staffId, baseSalary);

            this.salesTotal = salesTotal;
            this.commissionRate = commissionRate;
        }

        // Calculate pay
        @Override
        public double calculatePay() {

            double commission = salesTotal * commissionRate;

            return super.calculatePay() + commission;
        }

        // Get role
        @Override
        public String getRole() {
            return "Commission";
        }

        // Get sales total
        public double getSalesTotal() {
            return salesTotal;
        }
}

