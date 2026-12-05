# Documentación del Flujo de Trabajo Asistido (Agéntico)

## 1. Objetivo
Diseñar, implementar, documentar y validar el caso de uso **Gestionar Préstamo por Modalidad de Biblioteca** aplicando el patrón creacional **Abstract Factory** en Java, asegurando que el cliente dependa exclusivamente de interfaces, produzca dos familias completas de productos compatibles (*Física* y *Digital*), y entregue código en español, diagramas UML en SVG e infografía.

## 2. Entradas
* **Especificación funcional:** Dos variantes operativas de biblioteca (*Biblioteca Física* y *Biblioteca Digital*), cada una requiriendo dos productos relacionados y compatibles (`RecursoBibliografico` y `ComprobantePrestamo`).
* **Criterios de aceptación:**
  * Definición de fábrica abstracta (`FabricaModalidadBiblioteca`) y dos fábricas concretas (`FabricaBibliotecaFisica`, `FabricaBibliotecaDigital`).
  * Cliente (`GestorPrestamoBiblioteca`) desacoplado de las clases concretas, interactuando solo con interfaces.
  * Demostración ejecutable de ambas familias y explicación comparativa frente a **Factory Method** en `README.md`.
* **Entregables obligatorios:** Código Java organizado en carpetas en español, `README.md`, `docs/flujo_agentico.md`, diagramas UML en `.svg` dentro de `docs/uml/` y `docs/infografia_patron.pdf`.

## 3. Pasos del Flujo de Trabajo
1. **Modelado de familias y productos:** Identificación de los dos productos abstractos (`RecursoBibliografico` y `ComprobantePrestamo`) y sus implementaciones concretas para las variantes física y digital.
2. **Implementación de fábricas y cliente:** Creación de `FabricaModalidadBiblioteca`, `FabricaBibliotecaFisica`, `FabricaBibliotecaDigital` y `GestorPrestamoBiblioteca`, incorporando verificación explícita de compatibilidad entre productos en `emitirPara(...)`.
3. **Elaboración de diagramas UML en SVG:** Generación vectorial de `diagrama_clases.svg` y `diagrama_secuencia.svg` mostrando la jerarquía de fábricas, productos y el flujo de ejecución de ambas variantes.
4. **Redacción de documentación e infografía:** Creación de `README.md` (con tabla comparativa entre Abstract Factory y Factory Method), `docs/flujo_agentico.md` y `docs/infografia_patron.pdf`.
5. **Compilación y pruebas de ejecución:** Validación con `javac` y `java` comprobando la ejecución de ambas variantes en `Main.java`.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA / Agente de Codificación (LLM):** Utilizado para estructurar los paquetes Java, diseñar las interfaces de fábricas y productos, generar los diagramas UML en SVG y redactar la documentación.
* **Compilador y Entorno Java (JDK):** `javac` y `java` para compilar los paquetes y verificar la compatibilidad entre familias.
* **Generador de Documentos PDF (ReportLab / Python):** Creación de la infografía `docs/infografia_patron.pdf`.
* **Control de Versiones (Git) y Navegador Web:** Gestión del repositorio e inspección visual de los gráficos `.svg`.

## 5. Archivos Generados
* `src/mx/com/cuh/biblioteca/productos/RecursoBibliografico.java`
* `src/mx/com/cuh/biblioteca/productos/ComprobantePrestamo.java`
* `src/mx/com/cuh/biblioteca/productos/fisico/LibroFisico.java`
* `src/mx/com/cuh/biblioteca/productos/fisico/ComprobanteImpresoTicket.java`
* `src/mx/com/cuh/biblioteca/productos/digital/LibroDigital.java`
* `src/mx/com/cuh/biblioteca/productos/digital/ComprobanteElectronicoCorreo.java`
* `src/mx/com/cuh/biblioteca/fabrica/FabricaModalidadBiblioteca.java`
* `src/mx/com/cuh/biblioteca/fabrica/FabricaBibliotecaFisica.java`
* `src/mx/com/cuh/biblioteca/fabrica/FabricaBibliotecaDigital.java`
* `src/mx/com/cuh/biblioteca/cliente/GestorPrestamoBiblioteca.java`
* `src/mx/com/cuh/biblioteca/Main.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana del Flujo Asistido
* **Verificación de desacoplamiento del cliente:** Se inspeccionó `GestorPrestamoBiblioteca.java` para confirmar que no contiene ninguna importación de los paquetes `productos.fisico` ni `productos.digital`.
* **Validación de compatibilidad entre productos:** Se comprobó que cada comprobante valida `obtenerModalidad()` del recurso recibido antes de emitirse, impidiendo mezclas cruzadas entre familias.
* **Revisión comparativa en README:** Se verificó que la diferencia entre Abstract Factory y Factory Method estuviera explicada con claridad y apoyada en ejemplos del dominio de biblioteca.
* **Inspección visual de UML e Infografía:** Se revisó la legibilidad de `diagrama_clases.svg`, `diagrama_secuencia.svg` y `docs/infografia_patron.pdf`.
