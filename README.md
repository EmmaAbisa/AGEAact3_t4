# Actividad 3 - CRUD con Spring Boot + JPA + MySQL

![alt text](img/image.png)

## Descripción
Proyecto que implementa un CRUD completo en Spring Boot conectado a una base de datos MySQL real, con dos entidades relacionadas (**Videojuego** y **Desarrollador**), usando arquitectura por capas (Repository, Service, Controller) y vistas Thymeleaf.

## Entidades y relación
- **Desarrollador**: id, nombre, paisOrigen, añoFundacion
- **Videojuego**: id, titulo, genero, añoLanzamiento, desarrollador (relación `@ManyToOne`)
- Un Desarrollador tiene muchos Videojuegos (`@OneToMany` / `@ManyToOne`)

![alt text](img/image-1.png)

## Tecnologías usadas
- Spring Boot 4.0.7
- Spring Data JPA
- MySQL
- Thymeleaf
- Maven

## Cómo levantar el proyecto localmente

1. Clona el repositorio
2. Copia `application.properties.example` a `application.properties`
3. Rellena tus credenciales reales de MySQL en `application.properties`
4. Crea la base de datos: `CREATE DATABASE videojuegos_db;`
5. Corre el proyecto:
   ```bash
   ./mvnw spring-boot:run
   ```
6. Abre `http://localhost:8086/`

## Funcionalidad - Capturas de pantalla

### Menú de navegación (index)
![alt text](img/image-2.png)

### CREATE - Crear un Desarrollador
![alt text](img/image-3.png)

### CREATE - Crear un Videojuego 
![alt text](img/image-4.png)
![alt text](img/image-6.png)

### READ - Lista de Videojuegos 
![alt text](img/image-5.png)
![alt text](img/image-7.png)

### UPDATE - Editar un Videojuego
![alt text](img/image-8.png)
![alt text](img/image-9.png)

### DELETE - Eliminar un Videojuego
![alt text](img/image-10.png)
![alt text](img/image-11.png)

## Despliegue en VPS
- Proyecto corriendo en: `http://18.188.66.230:8086/`
- Base de datos MySQL instalada y corriendo en el mismo VPS
- Actividades 1 y 2 siguen corriendo en sus puertos originales sin verse afectadas

## Estructura del proyecto
```
src/main/java/.../models/        : Entidades (Videojuego, Desarrollador)
src/main/java/.../repository/    : Interfaces JpaRepository
src/main/java/.../service/       : Lógica de negocio
src/main/java/.../controller/    : Controladores MVC
src/main/resources/templates/    : Vistas Thymeleaf
src/main/resources/static/       : index.html (menú de navegación)
```