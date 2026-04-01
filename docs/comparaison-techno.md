# Comparaison technologique

## Quelle différence entre sockets TCP et WebSocket, REST ou gRPC ?

---

## Sockets TCP (ce projet)

Les sockets TCP représentent le niveau le plus bas de communication réseau applicative. Le protocole d'échange est entièrement défini par le développeur : dans ce projet, on utilise un protocole texte simple ligne par ligne (`PING`, `ECHO`, `ADD`...). Il n'y a aucun standard imposé, ce qui offre une flexibilité totale, mais oblige à tout gérer manuellement : format des messages, parsing, gestion des erreurs, encodage/décodage des octets.

**Avantages :** contrôle total, faible overhead, adapté aux communications simples entre services connus.  
**Inconvénients :** pas de standard, pas d'interopérabilité native, tout le protocole est à construire.

---

## WebSocket

WebSocket est un protocole de communication persistant et bidirectionnel, initialement basé sur HTTP puis upgradé vers le protocole WebSocket. Il est très utilisé pour les applications web en temps réel (chat, jeux en ligne, dashboards live). Contrairement aux sockets TCP purs, WebSocket s'intègre nativement dans les navigateurs sans nécessiter de bibliothèque externe.

**Différence principale avec ce projet :** WebSocket s'appuie sur HTTP pour l'établissement de la connexion et est conçu pour fonctionner dans un environnement web. Les sockets TCP purs sont plus bas niveau et ne dépendent d'aucun protocole applicatif supérieur.

---

## REST

REST (Representational State Transfer) est une architecture de communication basée sur HTTP. Les ressources sont identifiées par des URL et les opérations sont réalisées via des méthodes standardisées (`GET`, `POST`, `PUT`, `DELETE`). Chaque requête est indépendante (stateless) : le serveur ne conserve aucun état entre deux requêtes. REST est très répandu pour les APIs web.

**Différence principale avec ce projet :** avec REST, le protocole et le format des échanges (JSON, XML) sont standardisés. Ici, le protocole est inventé (texte brut). De plus, REST est sans état : notre serveur TCP maintient une connexion ouverte tout au long de la session.

---

## gRPC

gRPC est un framework RPC (Remote Procedure Call) moderne développé par Google. Il utilise HTTP/2 pour le transport et Protocol Buffers (format binaire) pour la sérialisation des données. Le contrat de service est défini dans un fichier `.proto` qui génère automatiquement le code client et serveur dans de nombreux langages. gRPC est très performant et adapté aux architectures microservices.

**Différence principale avec ce projet :** gRPC impose un contrat de service strict défini à l'avance, génère du code automatiquement et utilise un format binaire optimisé. Notre projet utilise du texte brut sans contrat, ce qui est beaucoup plus simple à mettre en place mais moins structuré et moins performant à grande échelle.

---

## Synthèse

| Technologie   | Niveau       | Protocole      | Usage typique                        |
|---------------|--------------|----------------|--------------------------------------|
| Sockets TCP   | Bas niveau   | Défini par le développeur | Communication directe entre services |
| WebSocket     | Applicatif   | WebSocket/HTTP | Applications web temps réel          |
| REST          | Applicatif   | HTTP + JSON    | APIs web stateless                   |
| gRPC          | Applicatif   | HTTP/2 + Protobuf | Microservices, haute performance   |

Les sockets TCP donnent un contrôle total mais demandent de tout construire. REST et WebSocket s'appuient sur HTTP et sont plus adaptés au web. gRPC est idéal pour des architectures microservices avec un contrat de service strict.
