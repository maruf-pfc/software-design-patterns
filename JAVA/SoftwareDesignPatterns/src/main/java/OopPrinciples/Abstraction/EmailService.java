package OopPrinciples.Abstraction;

public class EmailService {
    public void SendEmail(String to, String subject, String content){
        Connect();
        Authenticate();
        System.out.println("Sending email to " + to + " with subject " + subject);
        System.out.println("Email sent successfully");
        Disconnect();
    }

    private void Connect(){
        System.out.println("Connecting to email server");
    }

    private void Authenticate(){
        System.out.println("Authenticating to email server");
    }

    private void Disconnect(){
        System.out.println("Disconnecting email server");
    }
}
