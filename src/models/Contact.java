
package models;

public class Contact {

    // Privata variabler som lagrar kontaktens uppgifter.
    private String name;
    private String email;
    private String phone;

    // Konstruktor som används när ett nytt kontaktobjekt skapas.
    public Contact(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters används för att läsa de privata variablerna.

    // Returnerar kontaktens namn.
    public String getName() {
        return name;
    }

    // Returnerar kontaktens e-postadress.
    public String getEmail() {
        return email;
    }

    // Returnerar kontaktens telefonnummer.
    public String getPhone() {
        return phone;
    }
}
