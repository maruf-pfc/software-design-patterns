package OopPrinciples.Abstraction;

public class AbstractionExample {
    public static void Run(){
        // BadEmailService
//        BadEmailService badEmailService = new BadEmailService();
//        badEmailService.Connect();
//        badEmailService.Authenticate();
//        badEmailService.SendEmail("maruf@gmail.com");
//        badEmailService.Disconnect();

        // GoodEmailService
        EmailService emailService = new EmailService();
        emailService.SendEmail("maruf@gmail.com", "Software Design Patterns", "This is email body");
    }
}
