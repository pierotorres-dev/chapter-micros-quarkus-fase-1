# Microservicio de Consulta de Tipo de Cambio

Este es un microservicio simple construido con Quarkus que proporciona el tipo de cambio del día (compra/venta) y limita el número de consultas por cliente a 10 por día.

***

## 🚀 Requisitos Previos

Para poder levantar este proyecto, necesitarás tener instalado lo siguiente:

* **Java (JDK 21)**
* **Apache Maven**
* **Docker Desktop**

***

## ▶️ Cómo Levantar el Proyecto (Docker)

Esta es la forma recomendada y más sencilla para ejecutar el servicio. Solo necesitas Docker corriendo en tu máquina.

### 1. Construir la Imagen de Docker

Abre una terminal en la raíz del proyecto y ejecuta el siguiente comando para construir la imagen:

```bash
docker build -t tipo-cambio-service .
```

### 2. Ejecutar el Contenedor

Una vez construida la imagen, levanta el contenedor con este comando:

```bash
docker run -d -p 8080:8080 --name tipo-cambio-app tipo-cambio-service
```
Esto iniciará el servicio en segundo plano. La base de datos H2 es **en memoria**, por lo que se reiniciará cada vez que el contenedor se inicie.

### 3. Verificar que está funcionando

Puedes probar que el servicio está activo llamando al endpoint:

```bash
curl "http://localhost:8080/tipo-cambio?dni=12345678"
```
Deberías recibir una respuesta JSON con el tipo de cambio del día.

### Comandos útiles de Docker

* **Ver los logs:** `docker logs -f tipo-cambio-app`
* **Detener el contenedor:** `docker stop tipo-cambio-app`
* **Eliminar el contenedor:** `docker rm tipo-cambio-app`

***

## ⚙️ Documentación del API

### Endpoint de Consulta

* **Método:** `GET`
* **URL:** `/tipo-cambio`
* **Parámetros:**
    * `dni` (String, **obligatorio**): El DNI del cliente que realiza la consulta.

#### Ejemplo de Petición

```bash
curl "http://localhost:8080/tipo-cambio?dni=98765432"
```

#### Respuestas Posibles

* **`200 OK`**: Petición exitosa. El cuerpo de la respuesta contiene el tipo de cambio.
    ```json
    {
      "fecha": "2025-08-22",
      "sunat": 3.750,
      "compra": 3.745,
      "venta": 3.755
    }
    ```
* **`429 Too Many Requests`**: El cliente ha superado el límite de 10 consultas diarias.
    ```json
    {
      "error": "Ha superado el límite de 10 consultas diarias."
    }
    ```
* **`400 Bad Request`**: No se proporcionó el parámetro `dni`.

***

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 21
* **Framework:** Quarkus
* **Base de Datos:** H2 (En memoria)
* **Acceso a Datos:** Hibernate ORM con Panache
* **API:** RESTEasy Reactive con Jackson
* **Cliente HTTP:** Quarkus REST Client Reactive
* **Contenerización:** Docker