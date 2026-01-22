
# Metamapa - Plataforma colaborativa de mapeo de hechos

---

## Descripción del proyecto

Este repositorio contiene un proyecto realizado para la materia **Diseño de Sistemas de Información** en la **Universidad Tecnológica Nacional, Facultad Regional Buenos Aires** (UTN-FRBA).

El proyecto fue realizado para el trabajo práctico anual de la materia, y su objetivo es implementar un sistema de gestión de mapas conceptuales (metamapas) que permita a las ONG crear, editar y visualizar colecciones y hechos de interés de manera colaborativa.

Fue desarrollado utilizando **Java 17** y el framework **Spring Boot**, siguiendo las mejores prácticas de desarrollo de software y utilizando patrones de diseño adecuados para garantizar la calidad y mantenibilidad del código.

Además, se emplearon otras tecnologías como **Maven** para la gestión de dependencias, **MySQL** como sistema de gestión de bases de datos, y **Thymeleaf** para la generación de vistas web.

---

## Integrantes del equipo

| Apellido   | Nombre    | User de Github                            |
|------------|-----------|-------------------------------------------|
| Castelo    | Juan Cruz | [jccastelo](https://github.com/jccastelo) |
| De Angelis | Bruno     | [Brunosaurio](https://github.com/Brunosaurio)        |


---

## Características y funciones principales

---

## Cómo desplegar el proyecto

El proyecto se encuentra dockerizado y puede ejecutarse fácilmente utilizando **Docker Compose**, sin necesidad de instalar las dependencias de forma manual.

El despliegue completo del sistema se realiza ejecutando el siguiente comando en la raíz del proyecto:

```
docker-compose up --build
```

Este comando construye las imágenes necesarias y levanta todos los servicios definidos (aplicación Spring Boot y base de datos MySQL).

Para detener los contenedores y liberar los recursos utilizados, ejecutar:

```
docker-compose down
```

---

## Configuración del IDE (IntelliJ)

### Usar el SDK de Java 17

1. En **File/Project Structure...**, ir a **Project Settings | Project**
2. En **Project SDK** seleccionar la versión 17 y en **Project language level** seleccionar `17 - Sealed types, always-strict floating-point semantics`

![image](https://user-images.githubusercontent.com/39303639/228126065-221b9851-fb96-4f7f-a8e1-010732dc7ef6.png)

### Usar fin de linea unix
1. En **File/Settings...**, ir a **Editor | Code Style**.
2. En la lista **Line separator**, seleccionar `Unix and OS X (\n)`.

![image](https://user-images.githubusercontent.com/39303639/228126546-352289fa-8feb-4b39-99db-d8b860915fea.png)

### Tabular con dos espacios

1. En **File/Settings...**, ir a **Editor | Code Style | Java | Tabs and Indents**.
2. Cambiar **Tab size**, **Indent** y **Continuation indent** a 2, 2 y 4 respectivamente:

![image](https://user-images.githubusercontent.com/39303639/228127009-8c84ea72-969b-4e05-b311-45e3688a4164.png)

### Ordenar los imports

1. En **File/Settings...**, ir a **Editor | Code Style | Java | Imports**.
2. Cambiar **Class count to use import with '*'** y **Names count to use static import with '*'** a un número muy alto (ej: 99).
3. En **Import Layout**, dejarlo como se muestra a continuación:
    - `import static all other imports`
    - `<blank line>`
    - `import all other imports`

![image](https://user-images.githubusercontent.com/39303639/228126787-36f9ecff-27f2-4b99-bf11-a6bd89f67087.png)

### Instalar y configurar Checkstyle

1. Instalar el plugin https://plugins.jetbrains.com/plugin/1065-checkstyle-idea:
2. En **File/Settings...**, ir a **Tools | Checkstyle**.
3. Configurarlo activando los Checks de Google y la versión de Checkstyle `== 9.0.1`:

![image](https://github.com/dds-utn/java-base-project/assets/11719816/b1edc122-4675-4f8d-bffc-9e3d3366fac6)

