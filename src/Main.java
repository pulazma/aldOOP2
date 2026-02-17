public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(5, 3);
        r.display();

        Circle c = new Circle(4);
        c.display();

        BankAccount acc = new BankAccount("Aldik", 1000);
        acc.showBalance();

        acc.deposit(500);
        acc.showBalance();

        acc.withdraw(2000); // должно выдать ошибку (больше баланса)
        acc.withdraw(300);  // норм
        acc.showBalance();
    }
}