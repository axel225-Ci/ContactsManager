public class Main {
    public static void main(String[] args) {
        ContactsManager myContactsManager = new ContactsManager();

        Contact contact1 = new Contact();
        contact1.name = "Sandrine";
        contact1.phoneNumber = "0701020304";
        myContactsManager.addContact(contact1);

        String[] names = {"Koffi", "Aya", "Jean", "Marie"};
        String[] numbers = {"0505050505", "0102030405", "0708091011", "0145678910"};

        for (int i = 0; i < 4; i++) {
            Contact c = new Contact();
            c.name = names[i];
            c.phoneNumber = numbers[i];
            myContactsManager.addContact(c);
        }

        String searchName = "Sandrine";
        Contact result = myContactsManager.searchContact(searchName);

        if (result != null) {
            System.out.println("Le numéro de téléphone de " + searchName + " est : " + result.phoneNumber);
        } else {
            System.out.println("Contact non trouvé.");
        }
    }
}