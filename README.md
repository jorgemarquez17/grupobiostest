# Spring Boot REST Service

Servicio REST básico en Spring Boot que procesa y devuelve strings de diferentes formas.


### Opción 1: Con Maven
```bash
mvn spring-boot:run
```

### Opción 2: Compilar y ejecutar JAR
```bash
mvn clean package
java -jar target/spring-boot-rest-service-1.0.0.jar
```

## 📡 Endpoints Disponibles

### 1. GET - Path Variable
```bash
curl http://localhost:8080/api/mensajes/HolaMundo
```

**Respuesta:**
```json
{
  "resultado": "Mensaje recibido: HolaMundo",
  "longitud": 28,
  "timestamp": "2024-12-31T10:30:00",
  "status": "success"
}
```



### 2. POST - Respuesta Simple (Solo String)
```bash
curl -X POST http://localhost:8080/api/mensajes/simple \
  -H "Content-Type: application/json" \
  -d '{"mensaje":"Mensaje simple"}'
```

**Respuesta:**
```
Mensaje recibido: Mensaje simple
```

