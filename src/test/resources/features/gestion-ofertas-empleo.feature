# -----------------------------------------------------------------------------
# Feature: Validación del proceso de búsqueda y postulación en Computrabajo
# Propósito:
#   Asegurar que el usuario pueda buscar una oferta aplicando filtros y que el
#   sistema valide correctamente un captcha incorrecto durante la postulación.
#
# Author: Leslie Liseth Morales Casseres
# Fecha: 2-12-2025
# -------------------------------------------------------------------------------

Feature: Gestión de ofertas laborales en Computrabajo
  # Validación del flujo de búsqueda y postulación con captcha inválido.

  Background:
    Given el usuario accede al portal "https://www.computrabajo.com/"
    And selecciona el país "Colombia"
    Then valida que la pagina es "https://co.computrabajo.com/"

  Scenario Outline: Búsqueda filtrada de oferta QA en Guainía
    When Cuando realiza una búsqueda con "<lugar>" y "<cargo>"
    And aplica los filtros "<salario>" y "<experiencia>"
    Then Entonces debería visualizar la oferta "<oferta>" en "<lugar>"

    Examples:
      | lugar   | cargo | salario            | experiencia | oferta                      |
      | Guainía | qa    | Menos de $ 700.000 | 1 año       | Test automation Engineer QA |

