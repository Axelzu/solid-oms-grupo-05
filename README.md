
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 5
- Integrantes:
  - Alexander Cahueñas
  - David Puga
  - Kevin Chicaiza

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP | 1. OrderService contenía la lógica de generación de facturas.<br>2. OrderService enviaba las notificaciones de confirmación (método `sendNotification()`), dependía directamente de `EmailNotification` y armaba el mensaje. | 1. Se trasladó la generación de facturas a `InvoiceGenerator`.<br>2. Se trasladó el envío de notificaciones a `OrderNotifier` (método `sendConfirmation()`). | 1. El formato de las facturas puede cambiar sin modificar `OrderService`.<br>2. Las notificaciones (mensaje o canal) pueden cambiar sin modificar `OrderService`. |
| OCP | 1. `DiscountCalculator` usaba una cadena de `if / else if` con los tipos de cliente escritos dentro.<br>2. Para agregar un nuevo descuento (como VIP) había que modificar la lógica de cálculo que ya funcionaba. | 1. Se creó la interfaz `DiscountPolicy` y una clase por política: `RegularDiscount` (5 %) y `PremiumDiscount` (10 %).<br>2. `DiscountCalculator` recorre las políticas registradas en `DiscountPolicies`; si ninguna aplica (OTHER), no hay descuento.<br>3. VIP (20 %) se agregó creando `VipDiscount` y registrándola, sin modificar `DiscountCalculator`. | 1. Se pueden agregar nuevas políticas de descuento sin modificar la lógica de cálculo.<br>2. Cada descuento está aislado en su propia clase, lo que reduce el riesgo de romper los existentes. |
| LSP | 1. El contrato de `pay()` decía que siempre se cobraba el monto completo, pero `DeferredPayment` devolvía 0, así que no cumplía ese contrato.<br>2. Por eso `OrderService` usaba `instanceof DeferredPayment` para darle un tratamiento especial, en lugar de confiar en la abstracción `Payment`. | 1. Se redefinió y documentó en `Payment` un contrato común y coherente con el negocio: `pay()` devuelve el monto cobrado inmediatamente, siempre entre 0 y el monto del pedido.<br>2. `CreditCardPayment` cobra el total ahora y `DeferredPayment` cobra 0 ahora; ambas cumplen el contrato.<br>3. Se eliminó el `instanceof` de `OrderService`, que ahora solo llama a `payment.pay(amount)`. | 1. Cualquier modalidad de pago puede sustituir a `Payment` sin que `OrderService` conozca su tipo concreto.<br>2. Se conservan las reglas de cobro inmediato y diferido, y una nueva modalidad solo debe cumplir el contrato.
| ISP |     1. `NotificationService` obligaba a implementar `sendEmail()`, `sendSMS()` y `sendPush()` en un solo contrato.<br>2. `EmailNotification` solo envía correos, pero tenía que implementar SMS y push lanzando `UnsupportedOperationException`.<br>3. El componente de confirmación (`OrderNotifier`) dependía de operaciones de SMS y push que nunca usa. | 1. Se dividió `NotificationService` en contratos específicos por canal: `EmailSender`, `SmsSender` y `PushSender`.<br>2. `EmailNotification` implementa solo `EmailSender`, sin métodos que no soporta.<br>3. `OrderNotifier` depende únicamente de `EmailSender`. | 1. Cada consumidor depende solo de las operaciones que necesita.<br>2. Cada canal puede evolucionar de forma independiente; un cambio en SMS o push no afecta al correo ni a la confirmación de pedidos.<br>3. Se eliminan las excepciones por capacidades no soportadas.         |
| DIP |       1. `OrderService` (lógica de alto nivel) creaba directamente `MemoryOrderRepository` (detalle de bajo nivel) con `new`.<br>2. Para usar otro mecanismo de almacenamiento había que modificar la lógica de procesamiento de pedidos. | 1. Se creó la interfaz `OrderRepository` con el contrato de almacenamiento y consulta (`save()` y `find()`, que devuelve `null` si el pedido no existe).<br>2. `OrderService` depende de `OrderRepository` y recibe la implementación por su constructor.<br>3. `MemoryOrderRepository` implementa el contrato y `Main` se lo entrega a `OrderService`.<br>4. Se creó `ListOrderRepository` (usa una lista) como implementación alternativa. | 1. Se puede cambiar el mecanismo de almacenamiento sin modificar `OrderService`.<br>2. Se demostró la sustitución: los mismos escenarios funcionan con el repositorio en memoria y con el alternativo.<br>3. `OrderService` es más fácil de probar, porque se le puede entregar cualquier repositorio.                 |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | PASS |

## 5. Conclusión grupal

La mejora más significativa fue DIP, porque completó el desacoplamiento
de `OrderService`. Al depender de la abstracción `OrderRepository` y
recibir la implementación desde el exterior, el almacenamiento puede
cambiar sin tocar la lógica de procesamiento, lo que se demostró con
dos repositorios distintos. Además, se apoya en lo logrado con los
otros principios: `OrderService` quedó como un coordinador que delega
facturación, notificaciones, descuentos y pagos en clases con
responsabilidades claras y contratos bien definidos, conservando el
comportamiento original y las ocho pruebas de regresión.

## 6. Instrucciones de ejecución

Los procedimientos generales (requisitos, Git y GitHub) están en
`GUIA_EJECUCION.md`. Todos los comandos se ejecutan desde la raíz del
proyecto, donde se encuentran `src`, `test` y `README.md`. No se
requieren Maven, Gradle, JUnit ni dependencias externas.

Antes de compilar, elimina la carpeta `out` si existe y vuelve a crearla:

```sh
mkdir out
```

### 6.1. Compilar y ejecutar la aplicación

```sh
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

Salida esperada:

```text
INVOICE A01 | total cents=9500 | collected cents=9500
EMAIL: Order confirmed: A01
INVOICE A02 | total cents=18000 | collected cents=0
EMAIL: Order confirmed: A02
INVOICE A03 | total cents=8000 | collected cents=8000
EMAIL: Order confirmed: A03
```

| Pedido | Cliente | Valor original | Descuento | Total | Pago | Cobrado inmediatamente |
|---|---|---:|---:|---:|---|---:|
| A01 | REGULAR | 10000 | 5 % | 9500 | Inmediato | 9500 |
| A02 | PREMIUM | 20000 | 10 % | 18000 | Diferido | 0 |
| A03 | VIP | 10000 | 20 % | 8000 | Inmediato | 8000 |

Los importes están en centavos.

### 6.2. Compilar todas las pruebas

Después de compilar la aplicación:

```sh
javac -cp out -d out -sourcepath src test/OrderManagementTest.java test/DiscountPolicyTest.java test/PaymentContractTest.java test/NotificationScenarioTest.java test/RepositorySubstitutionTest.java
```

Cada comprobación exitosa imprime `PASS`. Si una falla, se lanza
`AssertionError` y la ejecución se detiene.

### 6.3. Pruebas de regresión originales

```sh
java -cp out OrderManagementTest
```

Salida esperada:

```text
PASS: Regular discount
PASS: Premium discount
PASS: No discount
INVOICE T1 | total cents=9500 | collected cents=9500
EMAIL: Order confirmed: T1
PASS: Immediate payment
INVOICE T2 | total cents=18000 | collected cents=0
EMAIL: Order confirmed: T2
PASS: Deferred payment
PASS: Stored regular order
PASS: Stored deferred order
PASS: Unknown order
Passed: 8
```

### 6.4. SRP – Facturación y notificación separadas

SRP no agregó funcionalidad nueva; se verifica con la ejecución de la
aplicación (6.1) y las pruebas originales (6.3). Cada pedido debe
mostrar su línea `INVOICE` (generada por `InvoiceGenerator`) seguida de
su línea `EMAIL` (enviada por `OrderNotifier`), igual que en el
proyecto original.

### 6.5. OCP – Políticas de descuento y VIP

```sh
java -cp out DiscountPolicyTest
```

Salida esperada:

```text
PASS: REGULAR $100 -> $95
PASS: PREMIUM $100 -> $90
PASS: OTHER $100 -> $100
PASS: VIP $100 -> $80
Passed: 4
```

| Tipo de cliente | Valor original | Descuento | Valor final |
|---|---:|---:|---:|
| REGULAR | 10000 | 5 % | 9500 |
| PREMIUM | 10000 | 10 % | 9000 |
| OTHER | 10000 | 0 % | 10000 |
| VIP | 10000 | 20 % | 8000 |

Para agregar una nueva política se crea una clase que implemente
`DiscountPolicy` y se registra en `DiscountPolicies.defaults()`.
`DiscountCalculator` no se modifica.

### 6.6. LSP – Modalidades de pago

```sh
java -cp out PaymentContractTest
```

Salida esperada:

```text
INVOICE L1 | total cents=10000 | collected cents=10000
EMAIL: Order confirmed: L1
PASS: CreditCardPayment cobra 10000
INVOICE L2 | total cents=10000 | collected cents=0
EMAIL: Order confirmed: L2
PASS: DeferredPayment cobra 0
PASS: Pedido con tarjeta almacenado
PASS: Pedido diferido almacenado
PASS: Contrato de CreditCardPayment
PASS: Contrato de DeferredPayment
Passed: 6
```

| Modalidad | Valor del pedido | Cobro inmediato |
|---|---:|---:|
| CreditCardPayment | 10000 | 10000 |
| DeferredPayment | 10000 | 0 |

Ambas modalidades cumplen el contrato de `Payment`: el cobro inmediato
está siempre entre 0 y el monto del pedido.

### 6.7. ISP – Contratos de notificación

```sh
java -cp out NotificationScenarioTest
```

Salida esperada:

```text
INVOICE A01 | total cents=9500 | collected cents=9500
EMAIL: Order confirmed: A01
INVOICE A02 | total cents=18000 | collected cents=0
EMAIL: Order confirmed: A02
INVOICE A03 | total cents=8000 | collected cents=8000
EMAIL: Order confirmed: A03
PASS: REGULAR con pago inmediato
PASS: PREMIUM con pago diferido
PASS: VIP con descuento del 20 %
PASS: EmailNotification no implementa SMS
PASS: EmailNotification no implementa Push
Passed: 5
```

Se verifican los escenarios REGULAR con pago inmediato, PREMIUM con
pago diferido y VIP, cada uno con su factura y su confirmación por
correo, y que `EmailNotification` solo implemente el canal de correo.

### 6.8. DIP – Sustitución del repositorio

```sh
java -cp out RepositorySubstitutionTest
```

Salida esperada:

```text
INVOICE R1 | total cents=9500 | collected cents=9500
EMAIL: Order confirmed: R1
PASS: Memoria: pedido procesado
PASS: Memoria: pedido consultado
PASS: Memoria: almacenado en el repositorio recibido
PASS: Memoria: pedido inexistente devuelve null
INVOICE R1 | total cents=9500 | collected cents=9500
EMAIL: Order confirmed: R1
PASS: Alternativo: pedido procesado
PASS: Alternativo: pedido consultado
PASS: Alternativo: almacenado en el repositorio recibido
PASS: Alternativo: pedido inexistente devuelve null
Passed: 8
```

| Escenario | Resultado esperado |
|---|---|
| Repositorio en memoria (`MemoryOrderRepository`) | El pedido se procesa, almacena y consulta correctamente. |
| Repositorio alternativo (`ListOrderRepository`) | El pedido se procesa, almacena y consulta con la nueva implementación. |
| Pedido inexistente | `findOrder` devuelve `null`, igual que en el contrato original. |
| Sustitución del repositorio | Se usa la misma clase `OrderService` sin modificarla; solo cambia el repositorio que recibe por su constructor. |

### 6.9. Resumen de resultados

| Prueba | Principio | Resultado esperado |
|---|---|---|
| `OrderManagementTest` | Regresión original | `Passed: 8` |
| `DiscountPolicyTest` | OCP | `Passed: 4` |
| `PaymentContractTest` | LSP | `Passed: 6` |
| `NotificationScenarioTest` | ISP | `Passed: 5` |
| `RepositorySubstitutionTest` | DIP | `Passed: 8` |
