package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
    private static final int PRICE = 50;
    private TicketMachine machine;

    @BeforeEach
    void setUp() {
        machine = new TicketMachine(PRICE);
    }

    //exo 1
    @Test
    void priceIsCorrectlyInitialized() {
        assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
    }

    // exo 2
    @Test
    void insertMoneyChangesBalance() {
        machine.insertMoney(10);
        machine.insertMoney(20);
        assertEquals(30, machine.getBalance(), "La balance n'est pas correctement mise à jour");
    }

    // exo 3
    @Test
    void cannotPrintIfInsufficientBalance() {
        machine.insertMoney(PRICE - 1);
        boolean printed = machine.printTicket();
        assertFalse(printed, "Ne doit pas imprimer si balance < price");
        assertEquals(PRICE - 1, machine.getBalance(), "La balance ne doit pas changer si impression refusée");
        assertEquals(0, machine.getTotal(), "Le total ne doit pas être mis à jour si impression refusée");
    }

    // exo 4
    @Test
    void printsIfBalanceEnoughOrEqual() {
        machine.insertMoney(PRICE);
        assertTrue(machine.printTicket(), "Doit imprimer si balance >= price");
    }

    // exo 5
    @Test
    void balanceDecrementsByPriceOnPrint() {
        machine.insertMoney(PRICE + 30);
        machine.printTicket();
        assertEquals(30, machine.getBalance(), "La balance doit être décrémentée du prix");
    }

    // exo 6
    @Test
    void totalUpdatesOnlyOnSuccessfulPrint() {
        machine.insertMoney(PRICE - 10);
        assertEquals(0, machine.getTotal(), "Total ne doit pas changer avant impression");
        assertFalse(machine.printTicket(), "Impression refusée si insuffisant");
        assertEquals(0, machine.getTotal(), "Total ne doit pas changer si impression refusée");
        machine.insertMoney(10);
        assertTrue(machine.printTicket(), "Impression acceptée si suffisant");
        assertEquals(PRICE, machine.getTotal(), "Total doit augmenter du prix après impression");
    }

    // exo 7
    @Test
    void refundReturnsCurrentBalance() {
        machine.insertMoney(35);
        machine.insertMoney(5);
        int refunded = machine.refund();
        assertEquals(40, refunded, "Refund doit rendre la balance courante");
    }

    // exo 8
    @Test
    void refundResetsBalanceToZero() {
        machine.insertMoney(40);
        machine.refund();
        assertEquals(0, machine.getBalance(), "Refund doit remettre la balance à zéro");
    }

    // exo 9
    @Test
    void cannotInsertNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-1),
            "insertMoney doit refuser un montant négatif");
        assertEquals(0, machine.getBalance(), "Balance ne doit pas changer après tentative négative");
    }

    // 	exo 10
    @Test
    void cannotCreateMachineWithNonPositivePrice() {
        assertThrows(IllegalArgumentException.class, () -> new TicketMachine(0),
            "Le prix doit être strictement positif");
        assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-5),
            "Le prix doit être strictement positif");
    }

    
    @Test
    void multiplePrintsAccumulateTotalAndManageRemainder() {
        machine.insertMoney(PRICE * 2 + 10);
        assertTrue(machine.printTicket(), "1ere impression");
        assertTrue(machine.printTicket(), "2e impression");
        assertEquals(10, machine.getBalance(), "Doit rester le reliquat");
        assertEquals(PRICE * 2, machine.getTotal(), "Total cumulé sur deux tickets");
    }

    
    @Test
    void refundAfterSuccessfulPrintReturnsRemainderOnly() {
        machine.insertMoney(PRICE + 7);
        assertTrue(machine.printTicket(), "Impression ok");
        int refunded = machine.refund();
        assertEquals(7, refunded, "Refund ne rend que le reliquat");
        assertEquals(0, machine.getBalance(), "Balance à zéro après refund");
        assertEquals(PRICE, machine.getTotal(), "Total inchangé par refund");
    }
}

