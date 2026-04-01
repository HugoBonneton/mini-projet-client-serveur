import socket

HOST = "server"
PORT = 5000

client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
client.connect((HOST, PORT))

while True:
    msg = input("Commande : ")
    client.sendall(msg.encode())
    response = client.recv(1024).decode()
    print("Réponse :", response)
    if msg == "QUIT":
        break

client.close()
