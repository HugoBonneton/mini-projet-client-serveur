FROM python:3
WORKDIR /app
COPY src/ /app/
CMD ["python", "server.py"]
