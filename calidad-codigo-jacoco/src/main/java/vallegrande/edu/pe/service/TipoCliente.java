package vallegrande.edu.pe.service;

/**
 * Enumeración que define los tipos de cliente disponibles.
 * Cada tipo tiene un descuento asociado.
 */
public enum TipoCliente {
    VIP(0.20),           // 20% de descuento
    REGULAR(0.10),       // 10% de descuento
    OTRO(0.0);           // Sin descuento

    private final double descuentoPorcentaje;

    TipoCliente(double descuentoPorcentaje) {
        this.descuentoPorcentaje = descuentoPorcentaje;
    }

    public double getDescuentoPorcentaje() {
        return descuentoPorcentaje;
    }
}
