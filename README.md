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

Dentro de la carpeta:

```
database/
```

se encuentra el archivo:

```
pokedex.sql
```

que contiene la creación de las tablas.

Crear previamente una base de datos llamada:

```
pokedex
```

y ejecutar el script antes de iniciar la aplicación.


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