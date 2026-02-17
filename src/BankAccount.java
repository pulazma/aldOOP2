public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма пополнения должна быть больше 0");
            return;
        }
        this.balance += amount;
        System.out.println("Пополнение на " + amount + " выполнено.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма снятия должна быть больше 0");
            return;
        }

        if (amount > this.balance) {
            System.out.println("Ошибка: недостаточно средств. Доступно: " + this.balance);
            return;
        }

        this.balance -= amount;
        System.out.println("Снятие " + amount + " выполнено.");
    }

    public void showBalance() {
        System.out.println("BankAccount:");
        System.out.println("Owner: " + this.owner);
        System.out.println("Balance: " + this.balance);
        System.out.println();
    }
}