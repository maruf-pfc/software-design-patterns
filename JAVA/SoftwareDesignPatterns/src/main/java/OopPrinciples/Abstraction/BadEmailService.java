package OopPrinciples.Abstraction;

public class BadEmailService {
    public void SendEmail(String email){
        System.out.println("Sending email to "+email);
    }

    public void Connect(){
        System.out.println("Connecting to server");
    }

    public void Authenticate(){
        System.out.println("Authenticating to server");
    }

    public void Disconnect(){
        System.out.println("Disconnecting from server");
    }
}
