# Kafka Backend

Este proyecto utiliza Docker Compose para configurar y ejecutar un entorno de mensajería basado en Apache Kafka. Incluye servicios de Zookeeper, Kafka y Kafdrop para la gestión y visualización de mensajes en el clúster de Kafka.

## Contenido

El archivo `docker-compose.yml` define los siguientes servicios:

1. **Zookeeper**:
   - Imagen: `confluentinc/cp-zookeeper:6.2.4`
   - Puerto: `2181`
   - Función: Coordina y administra el clúster de Kafka.

2. **Kafka**:
   - Imagen: `confluentinc/cp-kafka:6.2.4`
   - Puertos: 
     - `9092`: Acceso externo al broker de Kafka.
     - `29092`: Comunicación interna entre servicios.
   - Función: Broker de mensajes que permite la publicación y suscripción de eventos.

3. **Kafdrop**:
   - Imagen: `obsidiandynamics/kafdrop:latest`
   - Puerto: `19000` (mapeado al puerto `9000` del contenedor).
   - Función: Interfaz web para visualizar y gestionar los tópicos y mensajes de Kafka.

## Requisitos previos

Antes de ejecutar este proyecto, asegúrate de tener instalado:

- [Docker](https://www.docker.com/)
- [Docker Compose](https://docs.docker.com/compose/)

## Instrucciones de uso

1. Clona este repositorio en tu máquina local:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd Kafka_Backend