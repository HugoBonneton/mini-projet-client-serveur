import socket
from datetime import datetime

HOST = "0.0.0.0"
PORT = 5000

server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
server.bind((HOST, PORT))
server.listen(1)

print(f"Serveur en écoute sur {HOST}:{PORT}")

conn, addr = server.accept()
print("Client connecté :", addr)

while True:
    data = conn.recv(1024)
    if not data:
        break

    message = data.decode().strip()

    if message == "PING":
        response = "PONG"
    elif message.startswith("ECHO "):
        response = message[5:]
    elif message.startswith("ADD "):
        parts = message.split()
        if len(parts) == 3:
            try:
                a = int(parts[1])
                b = int(parts[2])
                response = str(a + b)
            except ValueError:
                response = "ERROR format invalide"
        else:
            response = "ERROR format invalide"
    elif message == "TIME":
        response = datetime.now().strftime("%H:%M:%S")
    elif message == "HELP":
        response = "PING, ECHO <texte>, ADD <a> <b>, TIME, HELP, QUIT"
    elif message == "QUIT":
        response = "BYE"
        conn.sendall(response.encode())
        break
    else:
        response = "ERROR commande inconnue"

    conn.sendall(response.encode())

conn.close()
server.close()
