namespace SoftwareDesignPatterns.src.OopPrinciples.Abstraction
{
  public class BadEmailService
  {
    public void SendEmail()
    {
      Console.WriteLine("Sending Email...");
    }

    public void Connect()
    {
      Console.WriteLine("Connecting to email Server...");
    }

    public void Authenticate()
    {
      Console.WriteLine("Authenticating...");
    }

    public void Disconnect()
    {
      Console.WriteLine("Disconnecting from email server...");
    }
  }
}