# TiendaXYZ — Módulo de gestión de atributos

1. Introducción

Este repositorio contiene el desarrollo del módulo de gestión de atributos de TiendaXYZ como parte de las evidencias GA7-220501096-AA3-EV01 y GA7-220501096-AA3-EV02.

2. Alcance

- El módulo se desarrolla de acuerdo con los siguientes requisitos funcionales del proyecto:
    
RF-14 Gestión de tallas y colores: El sistema deberá permitir al administrador crear y eliminar tallas y colores disponibles para las variantes de los artículos.

RF-15 Gestión de categorías: El sistema deberá permitir al administrador crear, editar y eliminar categorías de los artículos del catálogo.

- El desarrollo no incluye los módulos de artículos ni de variantes.
- No se incluye una interfaz gráfica.

3. Funcionalidades

- Listar, registrar, editar y eliminar categorías.
- Listar, registrar y eliminar colores y tallas.
- Realizar las validaciones correspondientes al registro, edición y eliminación de atributos.

3.1. Validaciones implementadas

Categorías

- Nombre obligatorio.
- Longitud máxima de 50 caracteres para el nombre.
- Solo se permiten letras y espacios en el nombre.
- No se permiten nombres duplicados, independientemente del uso de mayúsculas y minúsculas.
- La categoría debe existir para poder editarla o eliminarla.

Colores

- Nombre y código hexadecimal obligatorios.
- Longitud máxima de 50 caracteres para el nombre.
- Solo se permiten letras y espacios en el nombre.
- El código hexadecimal debe tener el formato #RRGGBB.
- No se permiten nombres ni códigos hexadecimales duplicados, independientemente del uso de mayúsculas y minúsculas.
- El color debe existir para poder eliminarlo.

Tallas

- Nombre obligatorio.
- Longitud máxima de 50 caracteres para el nombre.
- Solo se permiten letras, números y espacios en el nombre.
- No se permiten nombres duplicados, independientemente del uso de mayúsculas y minúsculas.
- La talla debe existir para poder eliminarla.

4. Instrucciones de ejecución

4.1. Requisitos previos

- JDK 17.
- Servidor de bases de datos MySQL.
- Postman

 4.2. Configuración e inicio

- Descargar el repositorio y abrir una terminal en la carpeta raíz del proyecto, donde se encuentra el archivo pom.xml.

- Iniciar MySQL y ejecutar el script schema.sql de la carpeta sql para crear la base de datos tiendaxyz_atributos

- Crear un archivo .env en la raíz del proyecto tomando como referencia .env.example y configurar las credenciales de MySQL

- Ejecutar el siguiente comando en la terminal: .\mvnw.cmd spring-boot:run

Hibernate se encargará de crear o actualizar las tablas al iniciar la aplicación.

5. Uso del módulo

Una vez iniciada la aplicación, se pueden utilizar las funcionalidades del módulo mediante solicitudes HTTP desde Postman, de acuerdo con el siguiente procedimiento:

- Seleccionar el método HTTP correspondiente a la operación.
- Introducir http://localhost:8080 seguido de la ruta correspondiente a la operación
- En las operaciones de edición y eliminación, sustituir {id} por el identificador del registro correspondiente.
- En las operaciones de registro y edición, seleccionar la pestaña Body, elegir la opción raw, seleccionar JSON como formato e introducir los datos correspondientes sin incluir el identificador. En las operaciones de listado y eliminación no se deben proporcionar datos en el cuerpo de la solicitud.
- Presionar Send para ejecutar la solicitud y visualizar la respuesta.

5.1 Rutas y métodos HTTP

Categorías

Listar: GET /api/categorias
Registrar: POST /api/categorias
Editar: PUT /api/categorias/{id}
Eliminar: DELETE /api/categorias/{id}

Colores

Listar: GET /api/colores
Registrar: POST /api/colores
Eliminar: DELETE /api/colores/{id}

Tallas

Listar: GET /api/tallas
Registrar: POST /api/tallas
Eliminar: DELETE /api/tallas/{id}

5.2 Ejemplos de datos en formato JSON

Categorías

json
{
    "nombre": "Camisetas"
}


Colores

json
{
    "nombre": "Rojo",
    "codigoHex": "#FF0000"
}


Tallas

json
{
    "nombre": "XL"
}
