// See https://aka.ms/new-console-template for more information

using SoftwareDesignPatterns.src.OopPrinciples.Abstraction;

public static class AbstractionExample
{
  public static void Run()
  {
    // BadEmailService
    // BadEmailService badEmailService = new BadEmailService();
    // badEmailService.Connect();
    // badEmailService.Authenticate();
    // badEmailService.SendEmail();
    // badEmailService.Disconnect();

    // GoodEmailService
    EmailService emailService = new EmailService();
    emailService.SendEmail("Maruf", "maruf@gmail.com");
  }
}