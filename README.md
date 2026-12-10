TechRepair — Gestor de Órdenes de Servicio

Proyecto A) de Programacion Orientada a Objetos.
UNAH CAMPUS CORTES
Ingenieria en Sistemas Computacionales.

Integrantes: - Jose Alejandro Munoz Maradiaga: 20232030675
             - Jerar Alexander Meza Elvir: 20232001143


Estructura del Proyecto
GestorOrdenesdeServicio/
├── pom.xml
└── src/
    └── main/
        └── java/
            ├── Modelo/
            │   ├── EquipoReparacion.java
            │   ├── Smarthphone.java
            │   ├── Laptops.java
            │   └── ConsolaVideojuegos.java
            ├── servicio/
            │   └── GestorTaller.java
            ├── Vista/
            │   ├── FrmTechRepair.java
            │   └── FrmTechRepair.form
            └── com/mycompany/gestorordenesdeservicio/
                └── GestorOrdenesdeServicio.java



Para que sirven cada Paquete?

Modelo	Define la clase abstracta EquipoReparacion y sus subclases con las reglas de cálculo.

servicio	Administra las órdenes mediante GestorTaller, filtra estados, actualiza órdenes y calcula la recaudación.

Vista	Contiene FrmTechRepair, la interfaz gráfica de usuario.

GestorOrdenesdeServicio	Clase principal que inicia la aplicación.








