 public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Kwame Boateng", "STF-002", 35.0, 175.0),
            new CommissionEmployee("Efua Owusu", "STF-003", 2500.0, 18000.0, 0.08),
            new Intern("Kojo Appiah", "STF-004")
        };

        System.out.println("=== Staff Payroll Records ===");
        for (Employee member : staff) {
            System.out.println(member);
        }

        double total = Payroll.totalPayroll(staff);
        System.out.printf("%nTotal Payroll: GHS %.2f%n", total);

        Employee sample = staff[2]; // CommissionEmployee
        double defaultBonus = Payroll.calculateBonus(sample);
        double customBonus = Payroll.calculateBonus(sample, 15.0);
        System.out.printf("%n=== Bonus Calculation for %s ===%n", sample.getName());
        System.out.printf("Default bonus (10%%): GHS %.2f%n", defaultBonus);
        System.out.printf("Custom bonus (15%%):  GHS %.2f%n", customBonus);

        System.out.println("\n=== Pay Basis Descriptions ===");
        for (Employee member : staff) {
            System.out.println(Payroll.describe(member));
        }
    }
} 
    

