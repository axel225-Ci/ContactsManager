public class ContactsManager {
    // Champs de la classe
    Contact[] myFriends;
    int friendsCount;

    // Constructeur par défaut
    public ContactsManager() {
        this.friendsCount = 0;
        this.myFriends = new Contact[500];
    }

    // Méthode pour ajouter un contact
    public void addContact(Contact contact) {
        myFriends[friendsCount] = contact;
        friendsCount++;
    }

    // Méthode pour rechercher un contact par son nom
    public Contact searchContact(String searchName) {
        for (int i = 0; i < friendsCount; i++) {
            if (myFriends[i].name.equals(searchName)) {
                return myFriends[i];
            }
        }
        return null; // Retourne null si le contact n'est pas trouvé
    }
}