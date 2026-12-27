public final class Payroll {
    private static final double DEFAULT_BONUS_PERCENT = 10.0;

    private Payroll() {
        // Utility class
    }

    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Employee member : staff) {
            if (member != null) {
                total += member.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, DEFAULT_BONUS_PERCENT);
    }

    public static double calculateBonus(Employee e, double percent) {
        if (e == null) {
            return 0.0;
        }
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e == null) {
            return "No employee record.";
        }
        if (e instanceof HourlyEmployee hourly) {
            return String.format(
                "%s worked %.1f hours this period.",
                hourly.getName(),
                hourly.getHoursWorked()
            );
        }
        if (e instanceof CommissionEmployee commission) {
            return String.format(
                "%s made GHS %.2f in sales.",
                commission.getName(),
                commission.getSalesTotal()
            );
        }
        return String.format(
            "%s is on a fixed amount (GHS %.2f).",
            e.getName(),
            e.calculatePay()
        );
    }
}
