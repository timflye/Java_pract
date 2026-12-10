public class App {

    public static void main(String[] args) {

        // Создание участников
        Basic basic1 = new Basic("Иван", 2, "B001");
        Basic basic2 = new Basic("Анна", 3, "B002");

        Silver silver1 = new Silver("Пётр", 4, "S001");
        Silver silver2 = new Silver("Мария", 5, "S002");

        Gold gold1 = new Gold("Олег", 6, "G001");
        Gold gold2 = new Gold("Елена", 8, "G002");

        // Массив базового типа
        Member[] members = {
            basic1, basic2, silver1, silver2, gold1, gold2
        };

        // Массивы интерфейсных типов
        Notifiable[] notifications = {
            basic1, basic2, silver1, silver2, gold1, gold2
        };

        Identifiable[] identifiers = {
            basic1, basic2, silver1, silver2, gold1, gold2
        };

        // Создание сервиса
        MemberService service = new MemberService(
            members, notifications, identifiers
        );

        // Расчёт через анонимный класс
        Calculation anonymousCalculation = new Calculation() {
            @Override
            public double calculate(Member member) {
                return member.fee();
            }
        };

        double sum1 = service.calculateTotal(anonymousCalculation);

        // Расчёт через лямбду
        Calculation lambdaCalculation = member -> member.fee();

        double sum2 = service.calculateTotal(lambdaCalculation);

        System.out.println("Сумма через анонимный класс: " + sum1);
        System.out.println("Сумма через лямбду: " + sum2);

        System.out.println("\nОтбор участников:");

        // Первый порог
        double limit1 = 1000;

        Selection selection1 = member -> member.fee() > limit1;

        System.out.println("\nСтоимость больше 1000:");
        service.selectMembers(selection1);

        // Второй порог
        double limit2 = 2000;

        Selection selection2 = member -> member.fee() > limit2;

        System.out.println("\nСтоимость больше 2000:");
        service.selectMembers(selection2);

        // Ссылка на метод
        Runnable report = service::printReport;

        System.out.println("\nВызов отчёта:");
        report.run();
    }
}
