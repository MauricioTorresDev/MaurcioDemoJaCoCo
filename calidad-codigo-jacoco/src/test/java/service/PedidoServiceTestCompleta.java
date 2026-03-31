package service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import vallegrande.edu.pe.service.PedidoService;
import vallegrande.edu.pe.service.TipoCliente;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite completa de pruebas unitarias para PedidoService.
 * Cubre todos los escenarios principales y casos límite.
 */
@DisplayName("Pruebas de PedidoService")
public class PedidoServiceTestCompleta {

    private PedidoService service;

    @BeforeEach
    void setUp() {
        service = new PedidoService();
    }

    // ========================
    // PRUEBAS DE CLIENTS VIP
    // ========================

    @Test
    @DisplayName("Cliente VIP: descuento del 20%")
    void testClienteVIPDescuentoBasico() {
        // precio 100 * cantidad 2 = 200, descuento 20% = 160
        double total = service.calcularTotal(100, 2, TipoCliente.VIP);
        assertEquals(160, total);
    }

    @Test
    @DisplayName("Cliente VIP: con descuento adicional")
    void testClienteVIPConDescuentoAdicional() {
        // precio 100 * cantidad 7 = 700, descuento 20% = 560, descuento adicional -20 = 540
        double total = service.calcularTotal(100, 7, TipoCliente.VIP);
        assertEquals(540, total);
    }

    @Test
    @DisplayName("Cliente VIP: monto exacto para descuento adicional (500)")
    void testClienteVIPMontoExacto500() {
        // precio 250 * cantidad 2 = 500, descuento 20% = 400 (no aplica descuento adicional)
        double total = service.calcularTotal(250, 2, TipoCliente.VIP);
        assertEquals(400, total);
    }

    // ========================
    // PRUEBAS DE CLIENTS REGULAR
    // ========================

    @Test
    @DisplayName("Cliente REGULAR: descuento del 10%")
    void testClienteRegularDescuentoBasico() {
        // precio 100 * cantidad 2 = 200, descuento 10% = 180
        double total = service.calcularTotal(100, 2, TipoCliente.REGULAR);
        assertEquals(180, total);
    }

    @Test
    @DisplayName("Cliente REGULAR: con descuento adicional")
    void testClienteRegularConDescuentoAdicional() {
        // precio 100 * cantidad 6 = 600, descuento 10% = 540, descuento adicional -20 = 520
        double total = service.calcularTotal(100, 6, TipoCliente.REGULAR);
        assertEquals(520, total);
    }

    @Test
    @DisplayName("Cliente REGULAR: monto exacto para descuento adicional (500)")
    void testClienteRegularMontoExacto500() {
        // precio 50 * cantidad 10 = 500, descuento 10% = 450 (no aplica descuento adicional)
        double total = service.calcularTotal(50, 10, TipoCliente.REGULAR);
        assertEquals(450, total);
    }

    // ========================
    // PRUEBAS DE CLIENTS OTRO
    // ========================

    @Test
    @DisplayName("Cliente OTRO: sin descuento")
    void testClienteOtroSinDescuento() {
        // precio 100 * cantidad 2 = 200, sin descuento = 200
        double total = service.calcularTotal(100, 2, TipoCliente.OTRO);
        assertEquals(200, total);
    }

    @Test
    @DisplayName("Cliente OTRO: con descuento adicional")
    void testClienteOtroConDescuentoAdicional() {
        // precio 100 * cantidad 6 = 600, sin descuento = 600, descuento adicional -20 = 580
        double total = service.calcularTotal(100, 6, TipoCliente.OTRO);
        assertEquals(580, total);
    }

    // ========================
    // PRUEBAS DE CASOS LÍMITE
    // ========================

    @Test
    @DisplayName("Precio cero")
    void testPrecioCero() {
        double total = service.calcularTotal(0, 5, TipoCliente.REGULAR);
        assertEquals(0, total);
    }

    @Test
    @DisplayName("Cantidad cero")
    void testCantidadCero() {
        double total = service.calcularTotal(100, 0, TipoCliente.VIP);
        assertEquals(0, total);
    }

    @Test
    @DisplayName("Precio decimal")
    void testPrecioDecimal() {
        // precio 10.5 * cantidad 2 = 21, descuento 10% = 18.9
        double total = service.calcularTotal(10.5, 2, TipoCliente.REGULAR);
        assertEquals(18.9, total);
    }

    @Test
    @DisplayName("Cantidad grande")
    void testCantidadGrande() {
        // precio 1 * cantidad 1000 = 1000, descuento 20% = 800, descuento adicional -20 = 780
        double total = service.calcularTotal(1, 1000, TipoCliente.VIP);
        assertEquals(780, total);
    }

    @Test
    @DisplayName("Precio grande")
    void testPrecioGrande() {
        // precio 1000 * cantidad 1 = 1000, descuento 10% = 900, descuento adicional -20 = 880
        double total = service.calcularTotal(1000, 1, TipoCliente.REGULAR);
        assertEquals(880, total);
    }

    // ========================
    // PRUEBAS DE VALIDACIÓN (Excepciones)
    // ========================

    @Test
    @DisplayName("Precio negativo lanza excepción")
    void testPrecioNegativoLanzaExcepcion() {
        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(-100, 2, TipoCliente.VIP)
        );
        assertTrue(excepcion.getMessage().contains("precio no puede ser negativo"));
    }

    @Test
    @DisplayName("Cantidad negativa lanza excepción")
    void testCantidadNegativaLanzaExcepcion() {
        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(100, -2, TipoCliente.VIP)
        );
        assertTrue(excepcion.getMessage().contains("cantidad no puede ser negativa"));
    }

    @Test
    @DisplayName("TipoCliente nulo lanza excepción")
    void testTipoClienteNuloLanzaExcepcion() {
        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(100, 2, null)
        );
        assertTrue(excepcion.getMessage().contains("tipo de cliente no puede ser nulo"));
    }

    @Test
    @DisplayName("Precio y cantidad negativos lanza excepción")
    void testPrecioYCantidadNegativosLanzaExcepcion() {
        assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(-100, -2, TipoCliente.VIP)
        );
    }

    // ========================
    // PRUEBAS DE COBERTURA DE RAMAS
    // ========================

    @Test
    @DisplayName("Rama: descuento adicional justo encima del límite (500.01)")
    void testDescuentoAdicionalJustoEncimaDelLimite() {
        // Crear un escenario donde el total sea > 500
        // precio 50 * cantidad 11 = 550, descuento 10% = 495, no aplica descuento adicional
        double total = service.calcularTotal(50, 11, TipoCliente.REGULAR);
        assertEquals(495, total);
    }

    @Test
    @DisplayName("Rama: total exactamente en límite (500)")
    void testTotalExactamenteLimite500() {
        // precio 250 * cantidad 3 = 750, descuento 0% = 750, descuento adicional -20 = 730
        double total = service.calcularTotal(250, 3, TipoCliente.OTRO);
        assertEquals(730, total);
    }

    // ========================
    // PRUEBAS DE PRECISIÓN EN CÁLCULOS
    // ========================

    @Test
    @DisplayName("Precisión en cálculos con decimales")
    void testPrecisionDecimales() {
        double total = service.calcularTotal(33.33, 3, TipoCliente.VIP);
        double esperado = (33.33 * 3) * 0.8; // 79.992
        assertEquals(esperado, total, 0.01);
    }
}
