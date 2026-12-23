---
name: Implementar mantenedor de usuarios utilizando JDBC
about: Historia de Usuario
title: ''
labels: documentation
assignees: Karamon-C
type: Feature

---

---
name: User Story
about: Historia de usuario
title: 'Implementar mantenedor de usuarios utilizando JDBC'
labels: user-story, java, jdbc
assignees: ''
type: Feature
---

## 🎯 Historia de usuario

**Como:** Desarrollador Java.

**Quiero:** Crear un proyecto llamado `ProyectoMantenedorUsuariosJDBC` que permita administrar los usuarios almacenados en una base de datos mediante operaciones CRUD.

**Para:** Gestionar la información de los usuarios de manera sencilla, aplicando los conceptos de JDBC, conexión a bases de datos, patrón repositorio y programación orientada a objetos.

## 📋 Objetivo de la tarea

Desarrollar una aplicación Java que permita realizar las siguientes operaciones sobre la tabla `usuarios` de una base de datos:

1. **Actualizar:** modificar la información de un usuario existente.
2. **Eliminar:** eliminar un usuario mediante su identificador.
3. **Agregar:** registrar un nuevo usuario.
4. **Listar:** mostrar todos los usuarios almacenados en la base de datos.
5. **Salir:** cerrar la conexión con la base de datos y finalizar la aplicación.

### 🗄️ Estructura de la base de datos

Crear la tabla `usuarios` utilizando el siguiente esquema DDL:

```sql
CREATE TABLE `usuarios` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `username` VARCHAR(12) DEFAULT NULL,
    `password` VARCHAR(60) DEFAULT NULL,
    `email` VARCHAR(45) DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB;
```

### 🏗️ Clases e interfaces requeridas

Se deben implementar las siguientes clases e interfaces:

- **Usuario:** clase modelo que representa a un usuario, incluyendo los atributos correspondientes a las columnas de la tabla (`id`, `username`, `password` y `email`).
- **ConexionBaseDatos:** clase responsable de establecer y administrar la conexión con la base de datos mediante JDBC.
- **Repositorio<T>:** interfaz genérica que define las operaciones necesarias para la persistencia de datos.
- **UsuarioRepositorioImpl:** implementación de la interfaz genérica `Repositorio<T>`, encargada de ejecutar las operaciones CRUD sobre la tabla `usuarios`.
- **Clase principal (Main):** clase que contiene el método `main` y permite interactuar con el usuario mediante un menú de opciones.

### 🖥️ Implementación del menú de operaciones

La aplicación debe contar con un menú que permita seleccionar la operación que se desea ejecutar.

Se pueden utilizar cualquiera de las siguientes alternativas:

**Alternativa 1: Scanner**

Utilizar la clase `Scanner` para mostrar las opciones en consola y recibir la selección del usuario mediante el teclado.

**Alternativa 2: JOptionPane**

Utilizar la clase `JOptionPane` para mostrar un menú gráfico de selección de operaciones.

Como referencia, se propone la siguiente implementación:

```java
Map<String, Integer> operaciones = new HashMap<>();

operaciones.put("Actualizar", 1);
operaciones.put("Eliminar", 2);
operaciones.put("Agregar", 3);
operaciones.put("Listar", 4);
operaciones.put("Salir", 5);

Object[] opArreglo = operaciones.keySet().toArray();

Object opcion = JOptionPane.showInputDialog(
    null,
    "Seleccione una operación",
    "Mantenedor de Usuarios",
    JOptionPane.INFORMATION_MESSAGE,
    null,
    opArreglo,
    opArreglo[0]
);

if (opcion == null) {
    JOptionPane.showMessageDialog(
        null,
        "Debe seleccionar una operación"
    );
} else {
    int opcionIndice = operaciones.get(opcion.toString());

    // Implementar las operaciones mediante
    // una estructura switch o if-else.
}
```

### ⚙️ Consideraciones de funcionamiento

- Todos los datos necesarios para realizar las operaciones deben ser ingresados por el usuario mediante el teclado.
- La aplicación debe utilizar una estructura `do-while` para mantener el menú en ejecución.
- Después de completar cualquier operación distinta de salir, se debe volver a mostrar el menú principal.
- La opción **5 (Salir)** debe finalizar el ciclo de ejecución.
- Antes de finalizar el programa, se debe cerrar correctamente la conexión con la base de datos.
- Se debe gestionar adecuadamente la conexión y los recursos JDBC utilizados durante las operaciones.

## 👩🏽‍🎨 Interfaz de usuario

La aplicación podrá implementar una interfaz de consola mediante `Scanner` o una interfaz gráfica sencilla mediante `JOptionPane`.

En ambos casos, debe permitir:

- Visualizar las cinco opciones disponibles.
- Seleccionar la operación que se desea realizar.
- Ingresar los datos requeridos para cada operación.
- Visualizar los resultados de las operaciones ejecutadas.
- Recibir mensajes informativos cuando una operación se complete o se produzca algún error.

## ✅ Criterios de aceptación (Definición de hecho)

Esta tarea se considerará terminada y lista para revisión únicamente cuando se cumplan los siguientes criterios:

### Implementación

- [ ] Se crea correctamente el proyecto `ProyectoMantenedorUsuariosJDBC`.
- [ ] Se implementa la tabla `usuarios` utilizando el esquema DDL proporcionado.
- [ ] Se implementa la clase modelo `Usuario` con sus respectivos atributos, constructores y métodos de acceso.
- [ ] Se implementa la clase `ConexionBaseDatos` para gestionar la conexión mediante JDBC.
- [ ] Se define la interfaz genérica `Repositorio<T>` con las operaciones de persistencia correspondientes.
- [ ] Se implementa `UsuarioRepositorioImpl` a partir de la interfaz `Repositorio<T>`.

### Funcionalidades CRUD

- [ ] **Actualizar:** permite modificar los datos de un usuario existente.
- [ ] **Eliminar:** permite eliminar un usuario indicando su identificador.
- [ ] **Agregar:** permite registrar un nuevo usuario ingresando sus datos.
- [ ] **Listar:** permite consultar y mostrar todos los usuarios registrados en la base de datos.

### Menú y flujo de ejecución

- [ ] Se implementa un menú con las cinco opciones solicitadas.
- [ ] Se permite seleccionar las operaciones mediante `Scanner` o `JOptionPane`.
- [ ] Se utiliza una estructura `switch` o `if-else` para ejecutar la operación seleccionada.
- [ ] Se utiliza un ciclo `do-while` para mantener la aplicación en ejecución.
- [ ] Al finalizar cada operación, se vuelve a mostrar el menú principal.
- [ ] Al seleccionar la opción 5 (Salir), se cierra la conexión con la base de datos y finaliza el programa.

### Calidad y buenas prácticas

- [ ] Se gestionan adecuadamente las excepciones relacionadas con JDBC.
- [ ] Se cierran correctamente los recursos utilizados, como `Connection`, `PreparedStatement` y `ResultSet`.
- [ ] Se utilizan consultas parametrizadas mediante `PreparedStatement`.
- [ ] El código mantiene una separación adecuada entre el modelo, la conexión, el repositorio y la aplicación principal.
- [ ] La aplicación se ejecuta correctamente y las operaciones se reflejan en la base de datos.
- [ ] El código pasa las pruebas unitarias y/o de integración correspondientes.

## 📚 Referencias y recursos

- [Documentación oficial de JDBC - Oracle](https://docs.oracle.com/javase/tutorial/jdbc/)
- [Java SE - API JDBC](https://docs.oracle.com/en/java/javase/)
- [MySQL Documentation](https://dev.mysql.com/doc/)

## 🛑 Impedimentos detectados

Registrar aquí cualquier problema técnico o dependencia que impida completar la tarea.

- Pendiente de identificar durante la implementación.
