TechStore Inventory System-Java POO

Sistema de gestión de inventario y control de ventas desarrollado en **Java SE**. Este proyecto forma parte de mi portafolio como egresado de la carrera de **Sistemas de Información** en **ISIL**.

-Tecnologías Utilizadas
* **Lenguaje:** Java 24.
* **Paradigma:** Programación Orientada a Objetos (POO).
* **Gestión de Datos:** Java Collections Framework (ArrayList).

-Funcionalidades Principales
1- Sistema de Autenticación
 **Control de acceso mediante login (Usuario/Contraseña).**
 **Protección de métodos sensibles: El sistema verifica que el usuarioIdentificado no sea nulo antes de permitir búsquedas, ventas o eliminaciones.**

2- Gestión de Inventario (CRUD)
**Crear: Registro de productos con ID autogenerado, categoría, precio y stock inicial.**
**Leer: Listado completo de inventario y búsqueda específica por ID.**
**Eliminar: Remoción lógica de productos y usuarios del sistema.**

3- Lógica de Ventas
**Validación de existencia de producto por ID.**
**Control de Stock: Verificación automática de disponibilidad antes de procesar la transacción.**
**Cálculo automático de montos totales (S/) y actualización en tiempo real del inventario remanente.**

-Estructura del Proyecto
*`GestionTienda'.java`: Clase núcleo que contiene la lógica de negocio, validaciones y administración de las listas.
*`Principal.java`: Clase de entrada (Main) que gestiona la interacción con el usuario y el flujo de la aplicación.
*`Producto.java & Usuario.java`: Modelos de datos (POJOs) que representan las entidades del sistema.

## Autor
**Jordy Espinoza.C** - Desarrollador Backend Junior.
