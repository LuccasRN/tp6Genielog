package ticketmachine;

public class TicketMachine {
    private final int price;   
    private int balance;       
    private int total;         

    
    public TicketMachine(int ticketCost) {
        if (ticketCost <= 0) {
            throw new IllegalArgumentException("Ticket price must be positive");
        }
        this.price = ticketCost;
        this.balance = 0;
        this.total = 0;
    }

    public int getPrice() {
        return price;
    }

    public int getTotal() {
        return total;
    }

    public int getBalance() {
        return balance;
    }

    
    public void insertMoney(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Use a positive amount: " + amount);
        }
        balance += amount;
    }

    
    public int refund() {
        int amountToRefund = balance;
        balance = 0;
        return amountToRefund;
    }

    
    public boolean printTicket() {
        if (balance >= price) {
            System.out.println("##################");
            System.out.println("# The BlueJ Line");
            System.out.println("# Ticket");
            System.out.println("# " + price + " cents.");
            System.out.println("##################");
            System.out.println();

            total += price;
            balance -= price;
            return true;
        } else {
            System.out.println("You must insert at least " + (price - balance) + " more cents.");
            return false;
        }
    }
}
