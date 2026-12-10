public class Silver extends Member implements Notifiable, Identifiable {

    private String id;

    public Silver(String name, int months, String id) {
        super(name, months);
        this.id = id;
    }

    @Override
    public double fee() {
        return getMonths() * 250 + 500;
    }

    @Override
    public void notifyMember() {
        System.out.println("Уведомление для серебряного участника.");
    }

    @Override
    public String getId() {
        return id;
    }
}
