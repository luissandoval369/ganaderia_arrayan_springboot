# Sistema de Gestión Ganadera – Ganadería Arrayán

## Descripción del proyecto

Ganadería Arrayán es un sistema desarrollado con Java y Spring Boot que permite gestionar digitalmente la información del ganado y sus procesos de vacunación. Su objetivo es facilitar el registro, consulta, actualización y eliminación de información, utilizando una base de datos MySQL.

Este proyecto implementa una arquitectura por capas y servicios REST para la comunicación entre el sistema y sus usuarios o aplicaciones cliente.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Data JPA
- Hibernate
- MySQL
- Spring Web
- Jakarta Validation
- Postman
- Git y GitHub

## Módulos desarrollados

### 1. Gestión de Ganado

Permite:
- Registrar animales.
- Consultar todos los animales.
- Buscar un animal por su identificador.
- Actualizar la información de un animal.
- Eliminar registros de ganado.

### 2. Gestión de Vacunación

Permite:
- Registrar vacunaciones.
- Consultar el historial de vacunaciones.
- Buscar una vacunación por su identificador.
- Actualizar información de vacunación.
- Eliminar registros de vacunación.

## Arquitectura del proyecto

El proyecto está organizado en las siguientes capas:

- **Entity:** representa las entidades y sus campos.
- **Repository:** permite la comunicación con la base de datos mediante Spring Data JPA.
- **Service:** contiene la lógica de negocio.
- **Controller:** expone los servicios REST mediante endpoints HTTP.

## Endpoints REST

### Gestión de Ganado

| Método HTTP | Endpoint | Función |
|---|---|---|
| GET | `/api/ganado` | Consultar todos los animales |
| GET | `/api/ganado/{id}` | Consultar un animal por ID |
| POST | `/api/ganado` | Registrar un animal |
| PUT | `/api/ganado/{id}` | Actualizar un animal |
| DELETE | `/api/ganado/{id}` | Eliminar un animal |

### Gestión de Vacunación

| Método HTTP | Endpoint | Función |
|---|---|---|
| GET | `/api/vacunaciones` | Consultar todas las vacunaciones |
| GET | `/api/vacunaciones/{id}` | Consultar una vacunación por ID |
| POST | `/api/vacunaciones` | Registrar una vacunación |
| PUT | `/api/vacunaciones/{id}` | Actualizar una vacunación |
| DELETE | `/api/vacunaciones/{id}` | Eliminar una vacunación |

## Base de datos

El sistema utiliza MySQL y se conecta a la base de datos existente `GanaderiaArrayan`.

La configuración de conexión se encuentra en:

`src/main/resources/application.properties`

La contraseña se configura mediante la variable de entorno `DB_PASSWORD`, evitando almacenar credenciales directamente en el código fuente.

## Ejecución del proyecto

1. Tener instalado Java 21 o superior y Maven.
2. Tener MySQL en funcionamiento y disponible la base de datos `GanaderiaArrayan` con las tablas requeridas.
3. Configurar la variable de entorno `DB_PASSWORD` con la contraseña local de MySQL.
4. Abrir una terminal en la carpeta principal del proyecto.
5. Ejecutar:

```bash
mvn spring-boot:run
```

La aplicación se ejecuta en:

`http://localhost:8080`

## Pruebas

Se realizaron pruebas de los servicios REST utilizando Postman, verificando las operaciones de creación, consulta, actualización y eliminación para los módulos de Gestión de Ganado y Gestión de Vacunación.

## Repositorio

GitHub: https://github.com/luissandoval369/ganaderia_arrayan_springboot

## Autor

Proyecto académico desarrollado para el programa de Análisis y Desarrollo de Software (ADSO) del SENA.