import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MemberProjectTest {

    private Member[] members;
    private MemberService service;

    @BeforeEach
    void setUp() {
        Basic basic1 = new Basic("Иван", 2, "B001");
        Basic basic2 = new Basic("Анна", 3, "B002");
        Silver silver1 = new Silver("Пётр", 4, "S001");
        Silver silver2 = new Silver("Мария", 5, "S002");
        Gold gold1 = new Gold("Олег", 6, "G001");
        Gold gold2 = new Gold("Елена", 8, "G002");

        members = new Member[] {
            basic1, basic2, silver1, silver2, gold1, gold2
        };

        Notifiable[] notifications = {
            basic1, basic2, silver1, silver2, gold1, gold2
        };

        Identifiable[] identifiers = {
            basic1, basic2, silver1, silver2, gold1, gold2
        };

        service = new MemberService(members, notifications, identifiers);
    }

    @Test
    @DisplayName("Basic рассчитывает стоимость по 300 за месяц")
    void basicFeeIsCalculatedCorrectly() {
        assertEquals(600.0, new Basic("Иван", 2, "B001").fee(), 0.001);
    }

    @Test
    @DisplayName("Silver рассчитывает стоимость по формуле месяца * 250 + 500")
    void silverFeeIsCalculatedCorrectly() {
        assertEquals(1500.0, new Silver("Пётр", 4, "S001").fee(), 0.001);
    }

    @Test
    @DisplayName("Gold рассчитывает стоимость по формуле месяца * 200 + 1000")
    void goldFeeIsCalculatedCorrectly() {
        assertEquals(2200.0, new Gold("Олег", 6, "G001").fee(), 0.001);
    }

    @Test
    @DisplayName("Сервис рассчитывает общую сумму всех участников")
    void calculateTotalReturnsExpectedSum() {
        assertEquals(9550.0, service.calculateTotal(Member::fee), 0.001);
    }

    @Test
    @DisplayName("Лямбда-условие выбирает участников с оплатой больше 2000")
    void selectionPredicateFiltersMembers() {
        Selection selection = member -> member.fee() > 2000;

        assertFalse(selection.test(members[0]));
        assertFalse(selection.test(members[3]));
        assertTrue(selection.test(members[4]));
        assertTrue(selection.test(members[5]));
    }

    @Test
    @DisplayName("Участники возвращают свои идентификаторы")
    void membersReturnCorrectIds() {
        assertEquals("B001", ((Identifiable) members[0]).getId());
        assertEquals("S001", ((Identifiable) members[2]).getId());
        assertEquals("G001", ((Identifiable) members[4]).getId());
    }
}
