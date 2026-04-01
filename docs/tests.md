# Tests réalisés

Les tests sont effectués en attachant le conteneur client après démarrage :

```bash
docker compose up --build -d
docker attach mini_client
```

---

## Test 1 — PING

**Commande :**
```
PING
```

**Réponse obtenue :**
```
PONG
```

✅ Confirme que la connexion TCP entre le client et le serveur est établie.

---

## Test 2 — ECHO

**Commande :**
```
ECHO BONJOUR
```

**Réponse obtenue :**
```
BONJOUR
```

✅ Le serveur renvoie bien le texte passé après `ECHO`.

---

## Test 3 — ADD

**Commande :**
```
ADD 7 11
```

**Réponse obtenue :**
```
18
```

✅ Le calcul est correct. Le serveur parse bien les deux entiers et renvoie leur somme.

---

## Test 4 — TIME

**Commande :**
```
TIME
```

**Réponse obtenue :**
```
20:52:56
```

✅ L'heure du serveur est renvoyée au format `HH:MM:SS`.

---

## Test 5 — HELP

**Commande :**
```
HELP
```

**Réponse obtenue :**
```
PING, ECHO <texte>, ADD <a> <b>, TIME, HELP, QUIT
```

✅ La liste complète des commandes disponibles est affichée.

---

## Test 6 — Commande inconnue

**Commande :**
```
XYZ
```

**Réponse obtenue :**
```
ERROR commande inconnue
```

✅ La gestion des commandes inconnues fonctionne correctement.

---

## Test 7 — QUIT

**Commande :**
```
QUIT
```

**Réponse obtenue :**
```
BYE
```

✅ La connexion se ferme proprement, sans message d'erreur.

---

## Résumé

| Commande       | Résultat attendu            | Résultat obtenu | Statut |
|----------------|-----------------------------|-----------------|--------|
| `PING`         | `PONG`                      | `PONG`          | ✅     |
| `ECHO BONJOUR` | `BONJOUR`                   | `BONJOUR`       | ✅     |
| `ADD 7 11`     | `18`                        | `18`            | ✅     |
| `TIME`         | heure serveur               | `20:52:56`      | ✅     |
| `HELP`         | liste des commandes         | liste complète  | ✅     |
| `XYZ`          | `ERROR commande inconnue`   | `ERROR commande inconnue` | ✅ |
| `QUIT`         | `BYE`                       | `BYE`           | ✅     |

---

## Difficultés rencontrées

Lors des premiers tests, la commande `docker attach mini_client` renvoyait :

```
cannot attach to a stopped container
```

Le conteneur client s'arrêtait immédiatement car le serveur n'était pas encore prêt à accepter des connexions au moment où le client tentait de se connecter.

**Solution :** relancer en mode détaché puis attacher le client manuellement :

```bash
docker compose down
docker compose up --build -d
docker attach mini_client
```
