Casos de Prueba - Actualización de Precios

Test 1
Escenario: Actualizar precios cuando cambia el dólar
Dado un insumo con:
- precioUSD = 10
- valorDolarReferencia = 1000
- precioEnPesos = 10000
Cuando el sistema obtiene un dólar oficial de 1200
Entonces el valorDolarReferencia debe actualizarse a 1200
Y el precioEnPesos debe actualizarse a 12000
Y el insumo debe guardarse en la base de datos

Test 2 
Escenario: No actualizar precios si el dólar no cambió
Dado un insumo con:
- precioUSD = 10
- valorDolarReferencia = 1200
- precioEnPesos = 12000
Cuando el sistema obtiene un dólar oficial de 1200
Entonces el insumo no debe modificarse
Y no debe guardarse nuevamente en la base de datos

Test 3
Escenario: Ejecutar la tarea programada
Dado que el sistema está en ejecución
Cuando llega una nueva hora de lunes a viernes
Entonces debe ejecutarse automáticamente la actualización de precios