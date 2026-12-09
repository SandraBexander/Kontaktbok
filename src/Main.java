import models.Contact;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

Path file = Path.of("contacts.json");
Gson gson = new GsonBuilder().setPrettyPrinting().create();

void main() {


    // Scanner används för att läsa det användaren skriver.
    final Scanner scanner = new Scanner(System.in);

    // Skapar en tom lista som ska innehålla våra kontaktobjekt.
    final ArrayList<Contact> contacts = new ArrayList<>();

    // Läser in tidigare sparade kontakter.
    loadContacts(contacts);


    // Bestämmer om programmet ska fortsätta köras.
    boolean running = true;

    // Menyn visas om och om igen så länge running är true.
    while (running) {

        showMenu();

        // Läser användarens menyval som text.
        String input = scanner.nextLine();
        int choice;

        try {
            // Försöker omvandla texten till ett heltal.
            choice = Integer.parseInt(input);

        } catch (NumberFormatException e) {

            // Om användaren skriver något som inte är ett heltal.
            IO.println("Du måste ange en siffra!");

            // Börjar om loopen och visar menyn igen.
            continue;
        }

        // Alternativ 6 avslutar programmet.
        if (choice == 6) {
            saveContacts(contacts);
            IO.println("Kontaktboken avslutas!");
            running = false;

        } else {

            // Skickar menyvalet, Scanner och kontaktlistan
            // till metoden som hanterar användarens val.
            handleChoice(choice, scanner, contacts);

            // Väntar på Enter innan menyn visas igen.
            pauseMenu(scanner);
        }
    }

    // Stänger Scanner när programmet avslutas.
    scanner.close();
}


// Visar programmets huvudmeny.
void showMenu() {
    IO.println("╔══════════════════════════════════╗");
    IO.println("║          MIN KONTAKTBOK          ║");
    IO.println("╠══════════════════════════════════╣");
    IO.println("║  1. Lägg till kontakt            ║");
    IO.println("║  2. Visa alla kontakter          ║");
    IO.println("║  3. Visa en kontakt              ║");
    IO.println("║  4. Redigera kontakt             ║");
    IO.println("║  5. Ta bort kontakt              ║");
    IO.println("║  6. Avsluta                      ║");
    IO.println("╚══════════════════════════════════╝");
    IO.print("          Ditt val: ");
}

// Bestämmer vilken metod som ska köras beroende på menyvalet.
void handleChoice(int choice, Scanner scanner, ArrayList<Contact> contacts) {

    switch (choice) {
        case 1 -> addContact(scanner, contacts);

        case 2 -> showAllContacts(contacts);

        case 3 -> showContact(scanner, contacts);

        case 4 -> editContact(scanner, contacts);

        case 5 -> deleteContact(scanner, contacts);

        // Körs om användaren väljer ett nummer som inte finns i menyn.
        default -> IO.println("Ogiltigt menyval! Välj en siffra mellan 1-6.");
    }
}

// Låter användaren skapa en ny kontakt.
void addContact(Scanner scanner, ArrayList<Contact> contacts) {

// Läser in och validerar kontaktens namn.
    String name = readName(scanner);

    // Läser in och validerar kontaktens e-postadress.
    String email = readEmail(scanner);

    String phone = readPhone(scanner);
    // Skapar ett nytt objekt av klassen Contact.
    Contact newContact = new Contact(name, email, phone);

    // Lägger till objektet i vår ArrayList.
    contacts.add(newContact);

    // Bekräftar att kontakten har lagts till.
    IO.println("Kontakten har lagts till!");
}

// Läser in text och tar bort onödiga mellanslag.
String readText(Scanner scanner, String question) {
    IO.print(question);
    return scanner.nextLine().trim();
}

// Läser in och validerar kontaktens namn.
String readName(Scanner scanner) {
    while (true) {
        String name = readText(scanner, "Ange kontaktens namn: ");

        if (name.isBlank()) {
            IO.println("Namnet får inte vara tomt!");
        } else if (name.matches(".*[0-9].*")) {
            IO.println("Namnet får inte innehålla siffror!");
        } else {
            return name;
        }
    }
}

// Läser in och validerar kontaktens e-postadress.
String readEmail(Scanner scanner) {
    while (true) {
        String email = readText(scanner, "Ange e-postadress: ");

        if (email.isBlank()) {
            IO.println("E-postadressen får inte vara tom!");
        } else if (!email.contains("@") || !email.contains(".")) {
            IO.println("Ange en giltig e-postadress!");
        } else {
            return email;
        }
    }
}

// Läser in och validerar kontaktens telefonnummer.
String readPhone(Scanner scanner) {
    while (true) {
        String phone = readText(scanner, "Ange telefonnummer: ");

        if (phone.isBlank()) {
            IO.println("Telefonnumret får inte vara tomt!");
        } else if (!phone.matches("[0-9]+")) {
            IO.println("Telefonnumret får endast innehålla siffror!");
        } else {
            return phone;
        }
    }
}

// Visar alla kontakter som finns i listan.
void showAllContacts(ArrayList<Contact> contacts) {
    IO.println();

    // Kontrollerar om kontaktlistan är tom.
    if (contacts.isEmpty()) {

        IO.println("Inga kontakter finns sparade.");

    } else {

        // For-each går igenom alla kontaktobjekt, ett i taget.
        for (Contact contact : contacts) {

            // Getters används för att läsa klassens privata variabler.
            IO.println("Namn: " + contact.getName());
            IO.println("E-post: " + contact.getEmail());
            IO.println("Telefon: " + contact.getPhone());
            IO.println();
        }
    }
}

// Visar en numrerad lista med kontakternas namn.
void showContactNames(ArrayList<Contact> contacts) {
    for (int i = 0; i < contacts.size(); i++) {
        IO.println((i + 1) + ". " + contacts.get(i).getName());
    }
}

// Visar information om en specifik kontakt.
void showContact(Scanner scanner, ArrayList<Contact> contacts) {

    // Avslutar metoden om det inte finns några kontakter.
    if (contacts.isEmpty()) {
        IO.println("Inga kontakter finns sparade.");
        return;
    }
    showContactNames(contacts);

    IO.print("Ange numret på kontakten du vill visa: ");
    String input = scanner.nextLine();

    int contactNumber;

    try {

        // Försöker omvandla användarens inmatning till ett heltal.
        contactNumber = Integer.parseInt(input);

    } catch (NumberFormatException e) {

        // Avslutar metoden om användaren inte skriver ett heltal.
        IO.println("Du måste ange en siffra!");
        return;
    }

    // Kontrollerar att numret motsvarar en kontakt i listan.
    if (contactNumber < 1 || contactNumber > contacts.size()) {

        IO.println("Kontakten finns inte!");
        return;
    }

    // Hämtar den valda kontakten.
    // Vi drar bort 1 eftersom listans första index är 0.
    Contact contact = contacts.get(contactNumber - 1);

    // Visar uppgifterna för den valda kontakten.
    IO.println("Namn: " + contact.getName());
    IO.println("E-post: " + contact.getEmail());
    IO.println("Telefon: " + contact.getPhone());
}

// Låter användaren redigera en befintlig kontakt.
void editContact(Scanner scanner, ArrayList<Contact> contacts) {

    // Kontrollerar om kontaktlistan är tom.
    if (contacts.isEmpty()) {
        IO.println("Inga kontakter finns att redigera.");
        return;
    }

    // Visar en numrerad lista med kontakternas namn.
    showContactNames(contacts);

// Läser in vilken kontakt användaren vill redigera.
    IO.print("Ange numret på kontakten du vill redigera: ");
    String input = scanner.nextLine();

    int contactNumber;

    try {
        contactNumber = Integer.parseInt(input);
    } catch (NumberFormatException e) {
        IO.println("Du måste ange en siffra!");
        return;
    }

// Kontrollerar att den valda kontakten finns.
    if (contactNumber < 1 || contactNumber > contacts.size()) {
        IO.println("Kontakten finns inte!");
        return;
    }

// Hämtar kontaktobjektet som ska redigeras.
    Contact contact = contacts.get(contactNumber - 1);

// Visar vilken kontakt användaren har valt.
    IO.println("Du har valt att redigera: " + contact.getName());

// Läser in och validerar de nya uppgifterna.
    String name = readName(scanner);
    String email = readEmail(scanner);
    String phone = readPhone(scanner);


// Uppdaterar kontaktens uppgifter.
    contact.setName(name);
    contact.setEmail(email);
    contact.setPhone(phone);


// Bekräftar att kontakten har uppdaterats.
    IO.println("Kontakten har uppdaterats!");
}


// Låter användaren ta bort en befintlig kontakt.
void deleteContact(Scanner scanner, ArrayList<Contact> contacts) {

    // Kontrollerar om kontaktlistan är tom.
    if (contacts.isEmpty()) {
        IO.println("Inga kontakter finns att ta bort.");
        return;
    }
    // Visar en numrerad lista med kontakternas namn.
    showContactNames(contacts);
    // Läser in vilken kontakt användaren vill ta bort.
    IO.print("Ange numret på kontakten du vill ta bort: ");
    String input = scanner.nextLine();

    int contactNumber;
    try {
        // Försöker omvandla användarens inmatning till ett heltal.
        contactNumber = Integer.parseInt(input);

    } catch (NumberFormatException e) {
        // Avslutar metoden om användaren inte skriver ett heltal.
        IO.println("Du måste ange en siffra!");
        return;
    }
    // Kontrollerar att numret motsvarar en kontakt i listan.
    if (contactNumber < 1 || contactNumber > contacts.size()) {
        IO.println("Kontakten finns inte!");
        return;


    }
    // Tar bort den valda kontakten från listan.
    contacts.remove(contactNumber - 1);

// Bekräftar att kontakten har tagits bort.
    IO.println("Kontakten har tagits bort!");
}

// Väntar tills användaren trycker Enter innan menyn visas igen.
void pauseMenu(Scanner scanner) {

    IO.println();
    IO.print("Tryck Enter för att återgå till menyn.");
    scanner.nextLine();
}

//sparar kontakterna till filen
void saveContacts(ArrayList<Contact> contacts) {
    try {
        Files.writeString(file, gson.toJson(contacts));
        IO.println("Sparade " + contacts.size() + " kontakter.");
    } catch (IOException e) {
        IO.println("Kunde inte spara: " + e.getMessage());
    }
}

// Läser in sparade kontakter från filen.
void loadContacts(ArrayList<Contact> contacts) {
    if (!Files.exists(file)) {
        return;
    }
    try {
        String json = Files.readString(file);
        Contact[] loadedContacts = gson.fromJson(json, Contact[].class);
        if (loadedContacts == null) {
            return;
        }
        for (Contact contact : loadedContacts) {
            contacts.add(contact);
        }

    } catch (IOException e) {
        IO.println("Kunde inte läsa filen: " + e.getMessage());
    }
}