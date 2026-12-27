package q4-abstraction;

public public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Faculty notice: Final semester timetable updates, venue assignments, "
            + "and exam rules have been posted to the portal. Please verify your seat number before "
            + "Monday morning.";

        service.add(new SmsNotification("0244123456", "Exam starts at 8:00 AM sharp."));
        service.add(new SmsNotification("0559876543", longSms));
        service.add(new SmsNotification("244123456", "Invalid Ghana number format."));
        service.add(new EmailNotification("registrar@ug.edu.gh", "Your registration slip is ready."));
        service.add(new EmailNotification("broken-email", "Missing domain dot."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New announcement in DCIT."));

        System.out.println("=== Sending Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-28 07:30");
    }
} {
    
}
