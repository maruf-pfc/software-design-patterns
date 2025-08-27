package OopPrinciples.Encapsulation;

public class BankAccount {
    private double balance;

    public BankAccount(double amount) {
        Deposit(amount);
    }

    public void Deposit(double amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be greater than 0");
        }

        this.balance += amount;
    }

    public void Withdraw(double amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Withdraw amount must be greater than 0");
        }

        if(amount > this.balance){
            throw new IllegalArgumentException("Withdraw amount must be less than or equal to balance");
        }

        this.balance -= amount;
    }

    public double GetBalance(){
        return this.balance;
    }
}
