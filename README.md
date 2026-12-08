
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
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
