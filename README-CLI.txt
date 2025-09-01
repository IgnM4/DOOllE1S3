README - Ejecución de la CLI (Tienda de Ropa MVC + Singleton + Decorator + Command)
========================================================================================

Proyecto Maven (Java) con interfaz de línea de comandos (CLI) para gestionar un
carrito de compras y aplicar descuentos. Todas las acciones se realizan desde el menú interactivo.

Clases clave de la CLI
----------------------
- Punto de entrada CLI:  com.dqr.exps1s3.cli.CliApp
- Bucle del menú:        com.dqr.exps1s3.cli.ConsoleMenu
- Utilidades entrada:    com.dqr.exps1s3.cli.Input
- Boleta/checkout:       com.dqr.exps1s3.cli.ReceiptPrinter

Arquitectura (resumen)
----------------------
- Model:       Product, User, Order (+ Order.LineItem)
- Pricing:     Component, Decorator, PercentDiscountDecorator, CategoryPercentDiscountDecorator, DiscountCommand, GlobalPercentDiscountCommand, CategoryPercentDiscountCommand, DiscountInvoker, DiscountManager (Singleton)
- Controller:  ProductController, CartController, DiscountController
- View:        ProductListView, CartView, DiscountView
- CLI:         CliApp, ConsoleMenu, Input, ReceiptPrinter
- Commands (carrito): AddItemCommand, RemoveItemCommand, CartInvoker

Requisitos
----------
- JDK 17+ 
- Maven 3.8+
-NetBeans 25

Códigos de descuento disponibles (por defecto)
----------------------------------------------
- SALE10  → Descuento global del 10%
- TOP20   → Descuento del 20% para categoría TOP
- COMBO10 → Aplica SALE10 y luego TOP20 (pipeline)

Ejecución en NetBeans 
-----------------------------------
1) Click derecho proyecto → Properties → Run.
2) Main Class: **com.dqr.exps1s3.cli.CliApp**
3) Run ▶

Ejecución por consola (Windows / PowerShell / Linux / macOS)
------------------------------------------------------------
OPCIÓN A: Ejecutar directamente la clase principal:
  mvn -q exec:java -Dexec.mainClass=com.dqr.exps1s3.cli.CliApp

OPCIÓN B: Empaquetar y ejecutar el JAR (si el pom tiene maven-jar-plugin con Main-Class):
  mvn -q clean package
  java -jar target/exps1s3-1.0-SNAPSHOT.jar

Flujo de uso (menú)
-------------------
Al ejecutar la CLI verá un menú similar a:
  1) Ver catálogo
  2) Agregar producto al carrito
  3) Quitar producto del carrito
  4) Aplicar código de descuento a ÍTEM
  5) Aplicar código de descuento a PEDIDO
  6) Ver carrito
  7) Finalizar compra
  8) Ayuda / ver códigos
  9) Salir

Ejemplo de sesión (manual)
--------------------------
1) Ver catálogo.
2) Agregar P01 x2 (SKU = P01, Cantidad = 2).
3) Agregar P03 x1.
4) Aplicar TOP20 al ÍTEM P01.
5) Aplicar SALE10 al PEDIDO.
6) Ver carrito: revisa subtotales, descuentos aplicados y total.
7) Finalizar compra: confirma para imprimir boleta.
8) Salir.

Solución de problemas comunes
-----------------------------
- “no se ha encontrado o cargado la clase principal ${packageClassName}”

  • Definir explícitamente la clase principal al ejecutar:
      mvn -q exec:java -Dexec.mainClass=com.dqr.exps1s3.cli.CliApp
  • En NetBeans: Properties → Run → Main Class (elige com.dqr.exps1s3.cli.CliApp).

