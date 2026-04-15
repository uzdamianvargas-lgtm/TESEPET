# TESEPET - Sistema de Gestión Veterinaria
Proyecto escolar para el TESE desarrollado en Java y MySQL.

## Configuración de la Base de Datos
Ejecuta el siguiente script en tu terminal de MySQL antes de correr el programa:
```sql
CREATE DATABASE tesepet_db;
USE tesepet_db;
CREATE TABLE mascotas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_tutor VARCHAR(100),
    celular_tutor VARCHAR(15),
    nombre_animal VARCHAR(50),
    raza VARCHAR(50),
    edad VARCHAR(20),
    sexo VARCHAR(10),
    especie VARCHAR(50),
    color VARCHAR(100)
);