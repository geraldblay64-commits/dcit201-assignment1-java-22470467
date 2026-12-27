public class SmsNotification extends Notification implements Schedulable {
    private static final int SMS_CHUNK_SIZE = 160;
    private static final double COST_PER_CHUNK = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        String msg = getMessage();
        if (msg.isEmpty()) {
            return 0.0;
        }
        int parts = (msg.length() + SMS_CHUNK_SIZE - 1) / SMS_CHUNK_SIZE;
        return parts * COST_PER_CHUNK;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format(
            "SCHEDULED [SMS] to %s for %s",
            getRecipient(),
            dateTime
        );
    }
}