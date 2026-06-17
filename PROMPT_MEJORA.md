# Prompt para Mejorar el Codigo Base

Copia y pega el siguiente contenido completo en un asistente de IA (Claude, ChatGPT, etc.)
para obtener un ZIP con el proyecto corregido y listo para compilar.

---

```
Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Exportación en ZIP
Empaqueta todos los archivos en un único archivo ZIP descargable respetando exactamente
la estructura de rutas indicada por los marcadores.
El ZIP debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: El ZIP debe estar listo para descargar al finalizar. No preguntes si el usuario
quiere generarlo. Simplemente genera el archivo y proporciona el enlace de descarga; No debes desplegar en el chat el resumen de lo que arreglaste al Zip, solo entregalo.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación o descripciones sin código, genera los archivos
correspondientes sin aplicar análisis de compilación
No agregues texto después del enlace de descarga del ZIP
No preguntes si el usuario quiere el ZIP: simplemente generalo siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:
// === ARCHIVO: src/main/java/com/pragma/api/Application.java ===
package com.pragma.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

// === ARCHIVO: src/main/java/com/pragma/api/controller/TransactionController.java ===
package com.pragma.api.controller;

import com.pragma.api.dto.TransactionDTO;
import com.pragma.api.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @Autowired
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @PostMapping
    public ResponseEntity<TransactionDTO> createTransaction(@RequestBody TransactionDTO transactionDTO) {
        return ResponseEntity.ok(transactionService.createTransaction(transactionDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionDTO> updateTransaction(@PathVariable Long id, @RequestBody TransactionDTO transactionDTO) {
        return ResponseEntity.ok(transactionService.updateTransaction(id, transactionDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok().build();
    }
}

// === ARCHIVO: src/main/java/com/pragma/api/service/TransactionService.java ===
package com.pragma.api.service;

import com.pragma.api.dto.TransactionDTO;
import com.pragma.api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<TransactionDTO> getAllTransactions() {
        // Implementación
        return null;
    }

    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        // Implementación
        return null;
    }

    public TransactionDTO updateTransaction(Long id, TransactionDTO transactionDTO) {
        // Implementación
        return null;
    }

    public void deleteTransaction(Long id) {
        // Implementación
    }
}

// === ARCHIVO: src/main/java/com/pragma/api/repository/TransactionRepository.java ===
package com.pragma.api.repository;

import com.pragma.api.dto.TransactionDTO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionRepository {

    public List<TransactionDTO> getAllTransactions() {
        // Implementación
        return null;
    }

    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        // Implementación
        return null;
    }

    public TransactionDTO updateTransaction(Long id, TransactionDTO transactionDTO) {
        // Implementación
        return null;
    }

    public void deleteTransaction(Long id) {
        // Implementación
    }
}

// === ARCHIVO: src/main/java/com/pragma/api/dto/TransactionDTO.java ===
package com.pragma.api.dto;

public class TransactionDTO {

    private Long id;
    private String description;
    private Double amount;

    // Getters y setters
}

// === ARCHIVO: src/test/resources/features/transaction.feature ===
Feature: Gestión de transacciones

  Scenario: Obtener todas las transacciones
    Given que el usuario quiere ver todas las transacciones
    When el usuario hace una petición GET a /api/transactions
    Then el usuario recibe una lista de transacciones

  Scenario: Crear una transacción
    Given que el usuario quiere crear una transacción
    And el usuario proporciona una descripción y un monto
    When el usuario hace una petición POST a /api/transactions
    Then el usuario recibe la transacción creada

  Scenario: Actualizar una transacción
    Given que el usuario quiere actualizar una transacción
    And el usuario proporciona un ID y los nuevos detalles de la transacción
    When el usuario hace una petición PUT a /api/transactions/{id}
    Then el usuario recibe la transacción actualizada

  Scenario: Eliminar una transacción
    Given que el usuario quiere eliminar una transacción
    And el usuario proporciona un ID
    When el usuario hace una petición DELETE a /api/transactions/{id}
    Then el usuario recibe una respuesta de éxito

// === ARCHIVO: src/test/java/com/pragma/api/stepdefinitions/TransactionStepDefinitions.java ===
package com.pragma.api.stepdefinitions;

import com.pragma.api.dto.TransactionDTO;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

@CucumberContextConfiguration
@SpringBootTest
public class TransactionStepDefinitions {

    @Given("que el usuario quiere ver todas las transacciones")
    public void queElUsuarioQuiereVerTodasLasTransacciones() {
        // Implementación
    }

    @When("el usuario hace una petición GET a /api/transactions")
    public void elUsuarioHaceUnaPeticionGETAApiTransactions() {
        // Implementación
    }

    @Then("el usuario recibe una lista de transacciones")
    public void elUsuarioRecibeUnaListaDeTransacciones() {
        // Implementación
    }

    @Given("que el usuario quiere crear una transacción")
    public void queElUsuarioQuiereCrearUnaTransaccion() {
        // Implementación
    }

    @Given("el usuario proporciona una descripción y un monto")
    public void elUsuarioProporcionaUnaDescripcionYUUnMonto() {
        // Implementación
    }

    @When("el usuario hace una petición POST a /api/transactions")
    public void elUsuarioHaceUnaPeticionPOSTAApiTransactions() {
        // Implementación
    }

    @Then("el usuario recibe la transacción creada")
    public void elUsuarioRecibeLaTransaccionCreada() {
        // Implementación
    }

    @Given("que el usuario quiere actualizar una transacción")
    public void queElUsuarioQuiereActualizarUnaTransaccion() {
        // Implementación
    }

    @Given("el usuario proporciona un ID y los nuevos detalles de la transacción")
    public void elUsuarioProporcionaUnIDYLosNuevosDetallesDeLaTransaccion() {
        // Implementación
    }

    @When("el usuario hace una petición PUT a /api/transactions/{id}")
    public void elUsuarioHaceUnaPeticionPUTAApiTransactionsId() {
        // Implementación
    }

    @Then("el usuario recibe la transacción actualizada")
    public void elUsuarioRecibeLaTransaccionActualizada() {
        // Implementación
    }

    @Given("que el usuario quiere eliminar una transacción")
    public void queElUsuarioQuiereEliminarUnaTransaccion() {
        // Implementación
    }

    @Given("el usuario proporciona un ID")
    public void elUsuarioProporcionaUnID() {
        // Implementación
    }

    @When("el usuario hace una petición DELETE a /api/transactions/{id}")
    public void elUsuarioHaceUnaPeticionDELETEAApiTransactionsId() {
        // Implementación
    }

    @Then("el usuario recibe una respuesta de éxito")
    public void elUsuarioRecibeUnaRespuestaDeExito() {
        // Implementación
    }
}

```
