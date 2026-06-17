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