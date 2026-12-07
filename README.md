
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
| LSP       |                        |                       |                    |
| ISP       |                        |                       |                    |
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
