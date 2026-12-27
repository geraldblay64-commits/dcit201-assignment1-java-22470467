import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> queue = new ArrayList<>();

    public void add(Notification notification) {
        if (notification != null) {
            queue.add(notification);
        }
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification n : queue) {
            String result = n.send();
            System.out.println(result);
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : queue) {
            if (n.isValidRecipient() && n instanceof Schedulable schedulable) {
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}