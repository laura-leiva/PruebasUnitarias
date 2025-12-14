# Estacionmaiento
Proyecto desarrollado en **Java** utilizando **JUnit 5** y la metodología **TDD (Test Driven Development)** para calcular y gestionar el cobro de un estacionamiento.

---

## Descripción
El sistema modela un estacionamiento que gestiona el cobro por permanencia de vehículos, aplicando reglas de negocio definidas. El sistema permite:
* Registrar la entrada de vehículos.
* Registrar la salida y calcular el monto a pagar según reglas de negocio.
* Manejar distintos tipos de vehículo con tarifas diferentes.
* Calcular el cobro por bloques de tiempo.
* Entregar algunas consultas básicas (tickets abiertos, tickets cerrados, total recaudado del día).

Toda la lógica está respaldada por pruebas unitarias en JUnit5.

---

## Tipos de Vehículo y Tarifas
| Tipo      | Tarifa por bloque (30 min) |
| --------- | -------------------------- |
| AUTO      | $800                       |
| MOTO      | $500                       |
| CAMIONETA | $1000                      |

* El cobro se hace por bloques de 30 minutos, redondeando hacia arriba.
* Duración cero o negativa retorna $0.
* Existe un **tope diario de $15.000**.
* Fin de semana se aplica un 10% de descuento.
  
---
## Diagrama UML
```
+-------------------+
| Estacionamiento   |
+-------------------+
| - tickets         |
| - calcularTarifas |
+-------------------+
| + registrarEntrada() |
| + registrarSalida()  |
| + totalRecaudadoDelDia() |
+-------------------+

          |
          v

+-------------------+
| Ticket            |
+-------------------+
| idTicket          |
| entrada           |
| salida            |
| montoCobrado      |
| estado            |
+-------------------+
| + estaAbierto()   |
| + estaCerrado()   |
+-------------------+
          |
          v
+-------------------+
| Vehiculo          |
+-------------------+
| patente           |
| tipo              |
+-------------------+

+----------------------+
| EstadoTicket (enum)  |
+----------------------+
| ABIERTO              |
| CERRADO              |
+----------------------+

+----------------------+
| TipoVehiculo (enum)  |
+----------------------+
| AUTO                 |
| MOTO                 |
| CAMIONETA            |
+----------------------+

+-------------------+
| CalcularTarifas   |
+-------------------+
| + calcularMonto() |
+-------------------+
```

---
## Instrucciones de Compilación

### Requisitos Previos

* Java JDK 17 o superior.
* Apache Maven 3.6 o superior.
* Sistema operativo compatible con Java.

### Clonar el repositorio
https://github.com/laura-leiva/PruebasUnitarias.git
### Navegar a la carpeta de la aplicación
```
cd estacionemineto-app
```
### Compilar el sistema
```bash
mvn clean compile
```
### Ejecutar la aplicación
```
mvn exec:java
```

## Pruebas Unitarias

### CalcularTarifasTest

* Cálculo correcto por bloque.
* Redondeo hacia arriba.
* Tope diario.
* Descuento de fin de semana.
* Tope + descuento.
* Duraciones inválidas.
* Tipo de vehículo nulo lanza excepción.

### EstacionamientoTest

* Registro de entrada crea ticket abierto.
* Registro de salida cierra ticket.
* No permite cerrar tickets inexistentes.
* Cálculo del total recaudado por día.

---

## Ejecutar Tests

Desde la raíz del proyecto:

```bash
mvn test
```

Resultado esperado:

```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running cl.uc.estacionamiento.CalcularTarifasTest
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

Running cl.uc.estacionamiento.EstacionamientoTest
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS

```

---

## Estructura del Proyecto

```
src
 ├── main/java/cl/uc/estacionamiento
 │    ├── Estacionamiento.java
 │    ├── EstadoTicket.java
 │    ├── CalcularTarifas.java
 │    ├── Main.java
 │    ├── Ticket.java
 │    ├── Vehiculo.java
 │    └── TipoVehiculo.java
 └── test/java/cl/uc/estacionamiento
      ├── EstacionamientoTest.java
      └── CalcularTarifasTest.java
```

---

En este proyecto se ha medido principalmente cobertura de sentencias, porque las pruebas unitarias ejecutan todas las instrucciones relevantes del código, incluyendo:
* Cálculo por bloques de tiempo
* Tope diario
* Descuento por fin de semana
* Duración cero o negativa.

Adicionalmente se alcanza cobertura de ramas, ya que los tests ejercitan explícitamente las distintas decisiones lógicas del sistema, tales como:
* Diferentes valores dependiendo del tipo de vehículo
* Condición de día hábil versus fin de semana

Este nivel de cobertura es adecuado para el alcance del proyecto, ya que el objetivo es validar las reglas de negocio mediante un enfoque TDD.Las pruebas se enfocan en asegurar que cada decisión relevante del sistema se comporte correctamente ante distintos escenarios, incluyendo casos normales y casos borde.



