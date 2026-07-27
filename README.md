# Pokedex Backend

Backend desarrollado con Spring Boot para la prueba técnica de Pokédex.

## Tecnologías

- Java 17
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Maven

## Funcionalidades

- Registro de Pokémon
- Edición de Pokémon
- Eliminación de Pokémon
- Consulta de Pokémon
- Filtrado por tipo
- Interfaz responsiva
- Base de datos PostgreSQL

## Requisitos

- Java 17
- Maven
- PostgreSQL

## Configuración

Crear una base de datos llamada:

```
pokedex
```

Modificar el archivo:

```
src/main/resources/application.properties
```

Ejemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/pokedex
spring.datasource.username=postgres
spring.datasource.password=123456
```

## Ejecutar

```bash
mvn clean install
mvn spring-boot:run
```

La API estará disponible en:

```
http://localhost:8080
```

## Endpoints principales

| Método | Endpoint                     | Descripción |
|---------|------------------------------|-------------|
| GET | /api/pokemones               | Obtener todos |
| GET | /api/pokemones/filtrar?tipo= | Filtrar por tipo |
| POST | /pokemones                   | Crear |
| PUT | /api/pokemones/{id}/nivel    | Actualizar |
| DELETE | /api/pokemones/{id}          | Eliminar |

## Autor

Mayant Gorgonio Tolentino