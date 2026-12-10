public class MemberService {

    private Member[] members;
    private Notifiable[] notifications;
    private Identifiable[] identifiers;

    public MemberService(Member[] members,
                         Notifiable[] notifications,
                         Identifiable[] identifiers) {

        this.members = members;
        this.notifications = notifications;
        this.identifiers = identifiers;
    }

    // Расчёт общей суммы
    public double calculateTotal(Calculation calculation) {
        double total = 0;

        for (Member member : members) {
            total += calculation.calculate(member);
        }

        return total;
    }

    // Отбор участников по условию
    public void selectMembers(Selection selection) {

        for (Member member : members) {
            if (selection.test(member)) {
                System.out.println(
                    member.getName() + " | Стоимость: " + member.fee()
                );
            }
        }
    }

    // Вывод отчёта
    public void printReport() {

        System.out.println("\nОТЧЁТ ПО УЧАСТНИКАМ");

        for (Member member : members) {
            System.out.println(
                member.getName() + " | Стоимость: " + member.fee()
            );
        }

        System.out.println("\nИДЕНТИФИКАТОРЫ:");

        for (Identifiable item : identifiers) {
            System.out.println(item.getId());
        }

        System.out.println("\nУВЕДОМЛЕНИЯ:");

        for (Notifiable item : notifications) {
            item.notifyMember();
            item.sendNotification();
        }
    }
}
