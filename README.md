# Sistema de Gestión de Biblioteca — Caso de Uso con Patrón Abstract Factory

## 1. Problema y Caso de Uso
En un sistema de gestión de biblioteca, el proceso de **Préstamo y Entrega de Recursos Bibliográficos** opera bajo dos variantes o modalidades distintas:
1. **Modalidad Física (Préstamo Presencial en Sala/Estantería):** Requiere localizar un ejemplar impreso en estantería física y emitir un comprobante en ticket impreso con instrucciones de devolución en mostrador.
2. **Modalidad Digital (Préstamo en Línea):** Requiere habilitar un libro electrónico con enlace cifrado/DRM y emitir un comprobante digital por correo electrónico con revocación automática al vencer el plazo.

Si el módulo cliente instanciara directamente las clases concretas mediante condicionales (`if (modalidad.equals("FISICA")) ... else ...`), existiría el riesgo de mezclar productos incompatibles (por ejemplo, generar un enlace DRM digital acompañado de un ticket físico de mostrador) y el código cliente quedaría acoplado a todas las clases concretas.

El caso de uso **Gestionar Préstamo por Modalidad de Biblioteca** aplica el patrón **Abstract Factory** para garantizar que cada variante del sistema produzca una **familia completa de objetos compatibles entre sí**, mientras el cliente trabaja únicamente contra interfaces.

---

## 2. Patrón Aplicado: Abstract Factory (Fábrica Abstracta)
Se implementó el patrón creacional **Abstract Factory** con los siguientes roles:
* **Fábrica Abstracta (`FabricaModalidadBiblioteca`):** Interfaz que declara los métodos de creación para cada tipo de producto de la familia (`crearRecurso(...)` y `crearComprobante(...)`).
* **Fábricas Concretas (2 Familias):**
  * `FabricaBibliotecaFisica`: Produce la familia presencial (`LibroFisico` + `ComprobanteImpresoTicket`).
  * `FabricaBibliotecaDigital`: Produce la familia electrónica (`LibroDigital` + `ComprobanteElectronicoCorreo`).
* **Productos Abstractos (2 Tipos de Producto Relacionados):**
  * `RecursoBibliografico`: Contrato común para el material prestado (`prepararAcceso()`, `obtenerModalidad()`).
  * `ComprobantePrestamo`: Contrato común para el justificante emitido (`emitirPara(RecursoBibliografico)`, `obtenerModalidad()`).
* **Productos Concretos:**
  * Familia Física: `LibroFisico` y `ComprobanteImpresoTicket`.
  * Familia Digital: `LibroDigital` y `ComprobanteElectronicoCorreo`.
* **Cliente (`GestorPrestamoBiblioteca` y `Main`):** Recibe una `FabricaModalidadBiblioteca` por composición y ejecuta el flujo completo sin conocer las clases concretas instanciadas.

---

## 3. Diferencia frente a Factory Method

Aunque ambos son patrones creacionales que desacoplan al cliente de las clases concretas, resuelven problemas de distinta escala estructural:

| Criterio | Factory Method (Método de Fábrica) | Abstract Factory (Fábrica Abstracta) |
| :--- | :--- | :--- |
| **Alcance de creación** | Crea **un único producto** (una sola jerarquía de clases). | Crea **familias completas de múltiples productos relacionados** y compatibles entre sí. |
| **Mecanismo principal** | Utiliza **herencia**: una clase creadora define un método fábrica que las subclases sobrescriben. | Utiliza **composición de objetos**: el cliente recibe una interfaz fábrica que agrupa varios métodos de creación. |
| **Garantía de compatibilidad** | No coordina compatibilidad entre distintos tipos de objetos. | Garantiza que todos los productos creados por una misma fábrica pertenezcan a la misma variante (ej. todos `FISICA` o todos `DIGITAL`). |
| **Ejemplo en Biblioteca** | Una clase `CreadorLibro` con un método `crearLibro()` que devuelve `LibroFisico` o `LibroDigital`. | `FabricaModalidadBiblioteca` crea simultáneamente `RecursoBibliografico` + `ComprobantePrestamo` compatibles para cada modalidad. |
| **Impacto al agregar variantes** | Se crea una nueva subclase creadora para ese único producto. | Se implementa una nueva fábrica concreta (ej. `FabricaBibliotecaAudiolibros`) que produce toda la familia compatible. |

---

## 4. Estructura de Carpetas
```text
proyecto-abstract-factory-biblioteca/
├── README.md
├── .gitignore
├── src/
│   └── mx/com/cuh/biblioteca/
│       ├── Main.java
│       ├── cliente/
│       │   └── GestorPrestamoBiblioteca.java
│       ├── fabrica/
│       │   ├── FabricaModalidadBiblioteca.java
│       │   ├── FabricaBibliotecaFisica.java
│       │   └── FabricaBibliotecaDigital.java
│       └── productos/
│           ├── RecursoBibliografico.java
│           ├── ComprobantePrestamo.java
│           ├── fisico/
│           │   ├── LibroFisico.java
│           │   └── ComprobanteImpresoTicket.java
│           └── digital/
│               ├── LibroDigital.java
│               └── ComprobanteElectronicoCorreo.java
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.pdf
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## 5. Requisitos
* **Java Development Kit (JDK):** Versión 17 o superior.
* Terminal o consola de comandos (Windows PowerShell, CMD, Linux o macOS).

## 6. Instrucciones para Compilar y Ejecutar
Desde la carpeta raíz del repositorio (`proyecto-abstract-factory-biblioteca/`):

1. **Compilar el proyecto:**
   ```bash
   javac -encoding UTF-8 -d out src/mx/com/cuh/biblioteca/productos/*.java src/mx/com/cuh/biblioteca/productos/fisico/*.java src/mx/com/cuh/biblioteca/productos/digital/*.java src/mx/com/cuh/biblioteca/fabrica/*.java src/mx/com/cuh/biblioteca/cliente/*.java src/mx/com/cuh/biblioteca/Main.java
   ```

2. **Ejecutar el programa:**
   ```bash
   java -cp out mx.com.cuh.biblioteca.Main
   ```
