public class Intern extends Employee{
        public Intern(String name, String staffId) {

            super(name, staffId, 1200);
        }

        // Get role
        @Override
        public String getRole() {
            return "Intern";
        }
}
