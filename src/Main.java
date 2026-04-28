public class Main {
    public static void main(String[] args) {
        // 1. Créez un objet ContactsManager en utilisant le constructeur par défaut
        ContactsManager myContactsManager = new ContactsManager();

        // 2 & 3. Créez des variables Contact, définissez les attributs et ajoutez-les
        // Contact 1
        Contact ami1 = new Contact();
        ami1.name = "Sandrine";
        ami1.phoneNumber = "0102030405";
        myContactsManager.addContact(ami1);

        // Contact 2
        Contact ami2 = new Contact();
        ami2.name = "Koffi";
        ami2.phoneNumber = "0505050505";
        myContactsManager.addContact(ami2);

        // Contact 3
        Contact ami3 = new Contact();
        ami3.name = "Aya";
        ami3.phoneNumber = "0707070707";
        myContactsManager.addContact(ami3);

        // Contact 4
        Contact ami4 = new Contact();
        ami4.name = "Marc";
        ami4.phoneNumber = "0101010101";
        myContactsManager.addContact(ami4);

        // Contact 5
        Contact ami5 = new Contact();
        ami5.name = "Sarah";
        ami5.phoneNumber = "0909090909";
        myContactsManager.addContact(ami5);

        // 4. Recherchez un contact en utilisant la méthode searchContact et affichez son numéro
        System.out.println("Recherche du contact 'Koffi' en cours...");
        Contact result = myContactsManager.searchContact("Koffi");

        if (result != null) {
            System.out.println("Succès ! Le numéro de téléphone de " + result.name + " est le : " + result.phoneNumber);
        } else {
            System.out.println("Erreur : Contact introuvable.");
        }
    }
}