# Blog API 📝

API REST para un sistema de blog con autenticación JWT desarrollada con Spring Boot.

## Tecnologías

- Java 21
- Spring Boot 3.5
- Spring Security + JWT
- Spring Data JPA
- MySQL
- Lombok
- Maven

## Endpoints

### Autenticación
| Método | Endpoint | Descripción | Auth |
|--------|----------|-------------|------|
| POST | /api/auth/register | Registrar usuario | No |
| POST | /api/auth/login | Iniciar sesión | No |

### Posts
| Método | Endpoint | Descripción | Auth |
|--------|----------|-------------|------|
| GET | /api/posts | Listar todos los posts | No |
| GET | /api/posts/{id} | Obtener post por ID | No |
| POST | /api/posts | Crear post | Sí |
| PUT | /api/posts/{id} | Editar post | Sí |
| DELETE | /api/posts/{id} | Eliminar post | Sí |

## Cómo correr el proyecto

### Requisitos
- Java 21+
- MySQL 8+
- Maven

### Pasos

1. Clonar el repositorio
```bash
git clone https://github.com/samuelLicht/blog-api.git
```

2. Crear la base de datos
```sql
CREATE DATABASE blog_db;
```

3. Configurar credenciales en `src/main/resources/application.properties`
```properties
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
```

4. Correr el proyecto
```bash
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`

## Autor

Samuel Díaz — [GitHub](https://github.com/samuelLicht) · [LinkedIn](https://www.linkedin.com/in/samuel-díaz-67abbb374)