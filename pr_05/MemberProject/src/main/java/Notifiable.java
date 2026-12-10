public interface Notifiable {

    void notifyMember();

    default void sendNotification() {
        System.out.println("Уведомление отправлено.");
    }
}
