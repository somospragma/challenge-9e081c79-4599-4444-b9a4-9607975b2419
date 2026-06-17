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