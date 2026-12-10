public class Basic extends Member implements Notifiable, Identifiable {

    private String id;

    public Basic(String name, int months, String id) {
        super(name, months);
        this.id = id;
    }

    @Override
    public double fee() {
        return getMonths() * 300;
    }

    @Override
    public void notifyMember() {
        System.out.println("Уведомление для базового участника.");
    }

    @Override
    public String getId() {
        return id;
    }
}
