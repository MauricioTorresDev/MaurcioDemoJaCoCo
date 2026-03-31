package vallegrande.edu.pe.service;

/**
 * Servicio para calcular el total de pedidos con descuentos.
 * Aplica descuentos según el tipo de cliente y el monto total.
 */
public class PedidoService {

    private static final double DESCUENTO_ADICIONAL_MONTO = 500.0;
    private static final double DESCUENTO_ADICIONAL = 20.0;

    /**
     * Calcula el total de un pedido aplicando descuentos.
     *
     * @param precio El precio unitario del producto (debe ser positivo)
     * @param cantidad La cantidad de unidades (debe ser positiva)
     * @param tipoCliente El tipo de cliente (VIP, REGULAR, OTRO)
     * @return El total del pedido después de aplicar descuentos
     * @throws IllegalArgumentException Si precio o cantidad son negativos,
     *                                  o si tipoCliente es null
     */
    public double calcularTotal(double precio, int cantidad, TipoCliente tipoCliente) {
        // Validación de parámetros
        validarParametros(precio, cantidad, tipoCliente);

        // Calcular subtotal
        double subtotal = calcularSubtotal(precio, cantidad);

        // Aplicar descuento por tipo de cliente
        double totalConDescuentoCliente = aplicarDescuentoCliente(subtotal, tipoCliente);

        // Aplicar descuento adicional si aplica
        double totalFinal = aplicarDescuentoAdicional(totalConDescuentoCliente);

        return totalFinal;
    }

    /**
     * Valida que los parámetros sean válidos.
     */
    private void validarParametros(double precio, int cantidad, TipoCliente tipoCliente) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo: " + precio);
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa: " + cantidad);
        }
        if (tipoCliente == null) {
            throw new IllegalArgumentException("El tipo de cliente no puede ser nulo");
        }
    }

    /**
     * Calcula el subtotal sin descuentos.
     */
    private double calcularSubtotal(double precio, int cantidad) {
        return precio * cantidad;
    }

    /**
     * Aplica descuento según el tipo de cliente.
     */
    private double aplicarDescuentoCliente(double subtotal, TipoCliente tipoCliente) {
        double descuento = subtotal * tipoCliente.getDescuentoPorcentaje();
        return subtotal - descuento;
    }

    /**
     * Aplica descuento adicional si el total supera cierto monto.
     */
    private double aplicarDescuentoAdicional(double total) {
        if (total > DESCUENTO_ADICIONAL_MONTO) {
            return total - DESCUENTO_ADICIONAL;
        }
        return total;
    }
}