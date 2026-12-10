public class Gold extends Member implements Notifiable, Identifiable {

    private String id;

    public Gold(String name, int months, String id) {
        super(name, months);
        this.id = id;
    }

    @Override
    public double fee() {
        return getMonths() * 200 + 1000;
    }

    @Override
    public void notifyMember() {
        System.out.println("Уведомление для золотого участника.");
    }

    @Override
    public String getId() {
        return id;
    }
}
