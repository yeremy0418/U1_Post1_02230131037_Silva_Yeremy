Violaciones encontradas

-La clase OrderManager hace de todo al mismo tiempo porque saca descuentos crea el codigo del pedido guarda datos en memoria escribe en archivo muestra mensajes y arma reportes entonces cuando tocas una cosa terminas tocando toda la clase y eso no es buena idea.

-Los descuentos estan amarrados con if dentro de createOrder y si mañana piden otro descuento toca abrir ese metodo y meter mano otra vez en lugar de solo agregar una pieza nueva.

-OrderManager esta pegado a cosas concretas como FileWriter y System out println entonces no se puede cambiar facil a base de datos o a un servicio de correo real y tambien se vuelve mas dificil probar el codigo.

-Los pedidos se guardan como arreglos de texto y se leen por posiciones como o 0 y o 3 eso es fragil porque nadie sabe a simple vista que significa cada posicion y cualquier cambio puede romper cosas sin que se note rapido.

-El impuesto y el reporte estan fijos porque calculateTax siempre usa la misma tasa y generateReport siempre saca el mismo formato asi que si cambia el pais o el tipo de reporte hay que volver a editar la clase principal.

