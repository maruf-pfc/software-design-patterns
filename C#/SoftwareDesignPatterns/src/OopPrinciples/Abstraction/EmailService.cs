class EmailService
{
  public void SendEmail(string name, string email)
  {
    Connect();
    Authenticate();
    Console.WriteLine($"Sending email to {name} at {email}");
    Console.WriteLine("Email sent successfully!");
    Disconnect();
  }

  // ALL THE BELOW METHODS ARE PRIVATE -- THEY ARE NOT EXPOSED TO OTHER CLASSES. OTHER CLASSES JUST WANT TO SEND EMAILS, NO NEED FOR THEM TO SEE ALL THE COMPLEX DETAILS OF CONNECTING TO MAIL SERVER, AUTHENTICATING, DISCONNECTING.

  private void Connect()
  {
    Console.WriteLine("Connecting to email server");
  }

  private void Authenticate()
  {
    Console.WriteLine("Authenticating");
  }

  private void Disconnect()
  {
    Console.WriteLine("Disconnecting from email server");
  }
}