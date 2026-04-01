# Architecture du projet

## Architecture logique

```
+------------------+         TCP         +------------------+
|      Client      |  <-------------->   |      Serveur     |
| envoie commande  |                     | analyse commande |
| reçoit réponse   |                     | renvoie réponse  |
+------------------+                     +------------------+
```

## Architecture avec Docker

```
+------------------------+
|      Docker Compose    |
|------------------------|
| service: server        |
| service: client        |
+------------------------+
           |
           v
+---------------------+     réseau Docker     +---------------------+
| conteneur client    | <-------------------> | conteneur serveur   |
| mini_client         |                       | mini_server         |
| lance client.py     |                       | écoute port TCP 5000|
+---------------------+                       +---------------------+
```

## Rôle du serveur

Le serveur (`server.py`) crée une socket TCP et écoute sur `0.0.0.0:5000` afin d'accepter les connexions depuis n'importe quelle interface réseau, y compris depuis le conteneur client Docker. Il accepte une connexion puis entre dans une boucle de traitement. Pour chaque commande reçue, il décode les octets, analyse le texte avec des conditions `if/elif`, produit une réponse et la renvoie au client. La connexion se ferme proprement après la commande `QUIT`.

## Rôle du client

Le client (`client.py`) crée une socket TCP et se connecte au serveur via le nom de service Docker `server:5000`. Dans Docker Compose, le nom du service fait office de nom DNS sur le réseau interne — il n'est donc pas nécessaire de connaître l'adresse IP du conteneur serveur. Le client entre ensuite dans une boucle interactive : l'utilisateur tape une commande, le client l'envoie, reçoit la réponse et l'affiche. Il se déconnecte proprement après `QUIT`.

## Port utilisé

Le port TCP **5000** est utilisé pour la communication entre les deux conteneurs.

## Rôle de Docker

Docker permet d'isoler le serveur et le client dans des conteneurs indépendants. Docker Compose orchestre le lancement des deux services et crée automatiquement un réseau interne. Le service `client` dépend du service `server` (`depends_on`) pour s'assurer que le serveur est démarré en premier. Les options `stdin_open: true` et `tty: true` permettent au conteneur client d'être interactif.
