# Mini-projet client/serveur TCP sous Docker

## Présentation

Ce projet consiste en un système client/serveur TCP conteneurisé avec Docker.  
Le serveur écoute sur un port TCP, reçoit des commandes textuelles envoyées par le client, les traite et renvoie une réponse. Le client se connecte au serveur, envoie des commandes et affiche les réponses.

**Langage :** Python  
**Technologies :** sockets TCP, Docker, Docker Compose

---

## Arborescence du projet

```
mini-projet-client-serveur/
├── compose.yml
├── Dockerfile
├── README.md
├── docs/
│   ├── architecture.md
│   ├── tests.md
│   └── comparaison-techno.md
├── src/
│   ├── server.py
│   └── client.py
└── captures/
    ├── build.png
    ├── lancement.png
    └── tests.png
```

---

## Lancement du projet

### Prérequis

- Docker installé
- Docker Compose disponible

### Build et démarrage

```bash
docker compose up --build
```

Cette commande construit les images et démarre les deux conteneurs (serveur et client).

### Attacher le client pour interagir

Dans un second terminal :

```bash
docker attach mini_client
```

### Arrêter le projet

```bash
docker compose down
```

---

## Commandes disponibles

| Commande       | Réponse attendue            |
|----------------|-----------------------------|
| `PING`         | `PONG`                      |
| `ECHO <texte>` | `<texte>`                   |
| `ADD <a> <b>`  | résultat de a + b           |
| `TIME`         | heure actuelle du serveur   |
| `HELP`         | liste des commandes         |
| `QUIT`         | `BYE` + fermeture connexion |
| commande inconnue | `ERROR commande inconnue` |

---

## Documentation complémentaire

- [Architecture](docs/architecture.md)
- [Tests réalisés](docs/tests.md)
- [Comparaison technologique](docs/comparaison-techno.md)
