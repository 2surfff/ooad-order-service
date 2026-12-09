package ua.edu.ucu.apps.orders.mail;

/** TODO: see MailTest and the README for the subject and the text. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client) + "\nWe prepared " + gift + " as a gift for you!";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
