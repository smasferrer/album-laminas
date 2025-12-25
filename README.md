## Álbum de Láminas - Backend

Proyecto Spring Boot + MySQL que expone la API solicitada en el examen.

### Arquitectura
La aplicación sigue una arquitectura por capas:

- **Controller**: expone la API REST.
- **Service**: contiene la lógica de negocio.
- **Repository**: acceso a datos mediante Spring Data JPA.
- **DTO**: objetos de entrada y salida para la API.
- **Entity**: mapeo JPA de la base de datos.
- **Exception**: manejo centralizado de errores con respuestas HTTP consistentes.

No se incluye lógica de negocio en los controladores.

### Requisitos previos
- Java 21
- MySQL con la base `album_laminas_db` y credenciales `app/app123`

El archivo `src/main/resources/application.properties` ya apunta a esa base. Ajusta los datos si tu entorno es diferente.

### Ejecutar la aplicación
```bash
./mvnw spring-boot:run
```
El servicio quedará disponible en `http://localhost:8080`.

### Health check
```bash
curl http://localhost:8080/health
```

### Álbumes
```bash
# Crear álbum
curl -X POST http://localhost:8080/api/albums \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Qatar 2022","descripcion":"Selecciones","totalLaminas":670}'

# Listar álbumes
curl http://localhost:8080/api/albums

# Detalle de un álbum
curl http://localhost:8080/api/albums/1

# Actualizar álbum
curl -X PUT http://localhost:8080/api/albums/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Qatar 2022","descripcion":"Completo","totalLaminas":670}'

# Eliminar álbum (elimina láminas asociadas)
curl -X DELETE http://localhost:8080/api/albums/1
```

### Láminas
```bash
# Crear lámina
curl -X POST http://localhost:8080/api/albums/1/laminas \
  -H "Content-Type: application/json" \
  -d '{"numero":10,"nombre":"Messi","estado":"PEGADA","cantidadRepetidas":0}'

# Listar láminas del álbum
curl http://localhost:8080/api/albums/1/laminas

# Actualizar lámina
curl -X PUT http://localhost:8080/api/albums/1/laminas/5 \
  -H "Content-Type: application/json" \
  -d '{"numero":10,"nombre":"Messi","estado":"REPETIDA","cantidadRepetidas":2}'

# Eliminar lámina
curl -X DELETE http://localhost:8080/api/albums/1/laminas/5
```

### Endpoints especiales
```bash
# Carga masiva / upsert
curl -X POST http://localhost:8080/api/albums/1/laminas/bulk \
  -H "Content-Type: application/json" \
  -d '[
        {"numero":1,"nombre":"Escudo AFA","estado":"PEGADA","cantidadRepetidas":0},
        {"numero":2,"nombre":"Emiliano Martínez","estado":"REPETIDA","cantidadRepetidas":3}
      ]'

# Faltantes
curl http://localhost:8080/api/albums/1/faltantes

# Repetidas
curl http://localhost:8080/api/albums/1/repetidas

# Subir foto (multipart)
curl -X POST http://localhost:8080/api/albums/1/laminas/5/foto \
  -F "file=@/ruta/a/foto.jpg"
```

Las respuestas son JSON (excepto `/health`). Las fotos se almacenan en la carpeta `uploads/` del proyecto y en la BD se guarda la ruta relativa.
