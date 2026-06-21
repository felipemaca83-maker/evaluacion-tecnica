Feature: Flujo de compra en Demoblaze

  Scenario: Realizar compra exitosa de dos productos
    Given el usuario navega a la pagina de inicio de demoblaze
    When agrega el producto "Samsung galaxy s6" al carrito
    And agrega el producto "Nokia lumia 1520" al carrito
    And visualiza el carrito
    And completa el formulario de compra
    Then la compra debe ser finalizada exitosamente