# 🏢 Sistema Gestor de Reservas de Salas

## 📋 Descripción
Sistema completo de gestión de reservas de salas desarrollado en Java con arquitectura en capas. Permite administrar usuarios, salas y reservas con validaciones robustas y manejo profesional de errores.

## 🏗️ Arquitectura del Proyecto

### Estructura de Capas
```
📦 ReservasApp/
├── 🔧 config/           # Configuración de base de datos
├── 🎯 controller/       # Controladores (lógica de presentación)
├── 💾 dao/              # Data Access Objects (acceso a datos)
├── 🔴 error/            # Excepciones personalizadas
├── 🌐 http/             # Respuestas HTTP
├── 📊 model/            # Entidades del dominio
├── ⚙️ service/          # Lógica de negocio
├── 🔍 util/             # Utilidades y validaciones
└── 🖥️ view/             # Interfaces de usuario
```

## ⚡ Funcionalidades

### 👥 Gestión de Usuarios
- ✅ Crear, leer, actualizar y eliminar usuarios
- ✅ Validación de DNI único
- ✅ Validación de email único y formato
- ✅ Búsqueda por DNI y email

### 🏠 Gestión de Salas
- ✅ CRUD completo de salas
- ✅ Descripción detallada de cada sala
- ✅ Validación de nombres únicos

### 📅 Sistema de Reservas
- ✅ Crear reservas con fecha y horarios
- ✅ Validación de conflictos de horarios
- ✅ Asociación usuario-sala
- ✅ Control de disponibilidad

## 🛠️ Tecnologías Utilizadas

- **Java 8+**
- **JDBC** - Conexión a base de datos
- **MySQL/PostgreSQL** - Base de datos
- **Maven** - Gestión de dependencias
- **Arquitectura en Capas** - Separación de responsabilidades

## 📦 Patrones de Diseño Implementados

- **Repository Pattern** - Abstracción del acceso a datos
- **Dependency Injection** - Inversión de dependencias
- **MVC (Model-View-Controller)** - Separación de presentación y lógica
- **DAO (Data Access Object)** - Encapsulación de acceso a datos

## ⚙️ Configuración del Proyecto

### Prerrequisitos
- Java JDK 8 o superior
- Base de datos MySQL/PostgreSQL
- IDE (IntelliJ IDEA, Eclipse, VS Code)

### Configuración de Base de Datos
1. Crear archivo `resources/db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/reservas_db
db.user=tu_usuario
db.password=tu_contraseña
```

### Estructura de Base de Datos
```sql
-- Tabla usuarios
CREATE TABLE user (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    dni VARCHAR(20) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

-- Tabla salas
CREATE TABLE room (
    id_room INT PRIMARY KEY AUTO_INCREMENT,
    room VARCHAR(50) UNIQUE NOT NULL,
    room_Description TEXT
);

-- Tabla reservas
CREATE TABLE reserve (
    id_Reserve INT PRIMARY KEY AUTO_INCREMENT,
    id_Room INT NOT NULL,
    date DATE NOT NULL,
    start_Time TIME NOT NULL,
    end_Time TIME NOT NULL,
    user_id INT NOT NULL,
    FOREIGN KEY (id_Room) REFERENCES room(id_room),
    FOREIGN KEY (user_id) REFERENCES user(user_id)
);
```

## 🚀 Cómo Ejecutar

1. **Clonar el repositorio**
```bash
git clone <url-del-repositorio>
cd Gestor-de-Reservas-de-Salas
```

2. **Configurar la base de datos**
   - Crear la base de datos
   - Ejecutar los scripts SQL
   - Configurar `db.properties`

3. **Compilar y ejecutar**
```bash
cd ReservasApp/src
javac -cp . app/Main.java
java app.Main
```

## 🔒 Características de Seguridad

- **PreparedStatements** - Prevención de SQL Injection
- **Validación de entrada** - Regex para todos los campos
- **Manejo de excepciones** - Excepciones personalizadas
- **Configuración externa** - Credenciales en archivos de propiedades

## 📊 Validaciones Implementadas

- ✅ Validación de emails con regex
- ✅ Validación de nombres (solo letras y espacios)
- ✅ Validación de números positivos
- ✅ Validación de horarios (inicio < fin)
- ✅ Validación de existencia de usuarios y salas
- ✅ Prevención de reservas duplicadas

## 🧪 Casos de Uso Principales

1. **Registro de Usuario**
   - Validar datos de entrada
   - Verificar DNI y email únicos
   - Crear usuario en base de datos

2. **Creación de Reserva**
   - Validar existencia de usuario y sala
   - Verificar disponibilidad de horarios
   - Crear reserva si no hay conflictos

3. **Consulta de Disponibilidad**
   - Listar salas disponibles
   - Verificar horarios ocupados
   - Mostrar información detallada

## 🔄 Manejo de Errores

El sistema implementa un manejo robusto de errores:

- **DataAccessException** - Errores de base de datos
- **NotFoundException** - Recursos no encontrados
- **ConflictException** - Conflictos de negocio
- **BadRequestException** - Datos inválidos
- **ServiceException** - Errores de lógica de negocio

## 👨‍💻 Autor

Desarrollado como proyecto de demostración de habilidades en Java y arquitectura de software.

## 📄 Licencia

Este proyecto es de uso educativo y de demostración.

---
⭐ **Proyecto desarrollado siguiendo las mejores prácticas de desarrollo de software**

