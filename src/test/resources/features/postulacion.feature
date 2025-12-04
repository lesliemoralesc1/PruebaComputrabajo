# -----------------------------------------------------------------------------
# Feature: Validación de postulación en Computrabajo
# Propósito:
#   Asegurar que el sistema valide correctamente un captcha incorrecto durante la postulación.
#
# Author: Leslie Liseth Morales Casseres
# Fecha: 2-12-2025
# ------------------------------------------------------------------------------

Feature: Validación de postulación con captcha inválido en Computrabajo

  Background:
    Given el usuario accede al portal "https://www.computrabajo.com/"
    And selecciona el país "Colombia"
    Then valida que la pagina es "https://co.computrabajo.com/"
    Given los datos iniciales:
      | lugar   | cargo | salario            | experiencia | oferta                      |
      | Guainía | qa    | Menos de $ 700.000 | 1 año       | Test automation Engineer QA |


  Scenario: Postulación con captcha inválido
    Given ha localizado la oferta "Test Automation Engineer QA" en "Guainía"
    When inicia la postulación a la oferta
    And ingresa el email
    And completa el formulario con datos válidos
    Then se debe mostrar un error indicando "La validación de Recaptcha ha fallado. Por favor, inténtalo de nuevo."