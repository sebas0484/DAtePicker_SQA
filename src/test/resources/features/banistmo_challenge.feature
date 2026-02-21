Feature: Skill Hacking Banistmo - Reto técnico de Automatización
  Realizar una automatización que acceda al sitio de Banistmo y valide la descarga

  Background:
    Given el usuario abre la página principal de Banistmo

  Scenario: Navegar a Proveedores y descargar la política de tratamiento de datos
    When el usuario selecciona la opción "Acerca de Nosotros"
    And el usuario selecciona la opción "Información Corporativa"
    And el usuario selecciona la opción "Proveedores"
    And el usuario selecciona "Descargar el documento" de políticas de proveedores
    Then la pantalla emergente debe ser la correcta
