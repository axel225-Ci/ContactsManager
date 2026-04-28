# Projet ContactsManager

## Description
`ContactsManager` est une application de console Java simple permettant de gérer un répertoire téléphonique. Ce projet a été réalisé pour démontrer la création d'objets, l'utilisation de constructeurs, et la manipulation de tableaux en programmation orientée objet.

## Fonctionnalités
- Création et instanciation de contacts (Nom et Numéro de téléphone).
- Ajout de contacts dans un gestionnaire (`ContactsManager`).
- Recherche d'un contact par son nom et affichage de ses coordonnées.

## Structure du code
Le projet est divisé en trois classes principales :
1. **`Contact`** : Le modèle de données définissant un contact.
2. **`ContactsManager`** : Le système de gestion qui stocke les contacts dans un tableau et gère la logique de recherche.
3. **`Main`** : Le point d'entrée du programme contenant les données de test.

## Instructions d'exécution
Pour exécuter ce projet localement sans erreurs :
1. Assurez-vous d'avoir le JDK (Java Development Kit) installé sur votre machine.
2. Clonez ce dépôt GitHub.
3. Ouvrez un terminal dans le dossier du projet.
4. Compilez les fichiers Java avec la commande :
   `javac Main.java ContactsManager.java Contact.java`
5. Exécutez le programme compilé avec :
   `java Main`