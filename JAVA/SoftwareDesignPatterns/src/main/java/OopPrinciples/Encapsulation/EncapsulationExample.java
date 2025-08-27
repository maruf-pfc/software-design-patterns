package OopPrinciples.Encapsulation;

public class EncapsulationExample {
    public static void Run(){
        // BadBankAccount
        BadBankAccount badBankAccount = new BadBankAccount();
        badBankAccount.balance = 100;
        System.out.println(badBankAccount.balance);

        // GoodBankAccount
        BankAccount bankAccount = new BankAccount(100);
        System.out.println(bankAccount.GetBalance());

        bankAccount.Deposit(50);
        System.out.println(bankAccount.GetBalance());

        bankAccount.Withdraw(100);
        System.out.println(bankAccount.GetBalance());
    }
}
