# Calculator Server Multithread

## Description
Projet **Calculator Server Multithread** en Java permettant à plusieurs clients de se connecter simultanément pour effectuer des opérations mathématiques (addition, soustraction, multiplication, division). Utilise sockets TCP/IP et multithreading pour gérer la concurrence et assurer des réponses rapides et fiables.

## Technologies utilisées
- Java SE 11
- Socket TCP/IP
- Multithreading
- IntelliJ IDEA (pour le développement)

## Structure du projet
- `CalculatorServer.java` : Initialise le serveur et gère les connexions entrantes.
- `ClientHandler.java` : Gère chaque client connecté dans un thread séparé.
- `CalculatorClient.java` : Interface client pour envoyer les requêtes et recevoir les résultats.
- `OperationRequest.java` : Modélise les requêtes de calcul envoyées par le client.
- `OperationResult.java` : Modélise les résultats retournés par le serveur.

## Fonctionnalités principales
1. Connexion simultanée de plusieurs clients.
2. Traitement sécurisé des requêtes de calcul.
3. Gestion des erreurs (division par zéro, entrée invalide).
4. Journalisation des requêtes et résultats côté serveur.

## Installation et exécution
1. Cloner le repository :
   ```bash
   git clone <lien_du_repository>
