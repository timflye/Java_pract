public abstract class Member {

    private String name;
    private int months;

    public Member(String name, int months) {
        this.name = name;
        this.months = months;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public abstract double fee();
}
