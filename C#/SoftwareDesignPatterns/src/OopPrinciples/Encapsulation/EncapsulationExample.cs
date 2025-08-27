// See https://aka.ms/new-console-template for more information

using SoftwareDesignPatterns.src.OopPrinciples.Encapsulation;

public static class EncapsulationExample
{
  public static void Run()
  {
    // BadEmailService
    // BadBankAccount badBankAccount = new BadBankAccount();
    // badBankAccount.balance = 100;
    // System.Console.WriteLine(badBankAccount.balance);

    // GoodBankAccount
    BankAccount bankAccount = new BankAccount(100);
    Console.WriteLine(bankAccount.GetBalance());

    bankAccount.Deposit(50);
    Console.WriteLine(bankAccount.GetBalance());

    bankAccount.Withdraw(100);
    Console.WriteLine(bankAccount.GetBalance());
  }
}