package service;

import org.junit.jupiter.api.Test;
import vallegrande.edu.pe.service.PedidoService;
import vallegrande.edu.pe.service.TipoCliente;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas básicas de PedidoService (originales, actualizadas con Enum).
 */
public class PedidoServiceTest {

    @Test
    public void testClienteVIP() {
        PedidoService service = new PedidoService();
        double total = service.calcularTotal(100, 2, TipoCliente.VIP);
        assertEquals(160, total);
    }

    @Test
    public void testClienteRegular() {
        PedidoService service = new PedidoService();
        double total = service.calcularTotal(100, 2, TipoCliente.REGULAR);
        assertEquals(180, total);
    }

    @Test
    public void testSinDescuento() {
        PedidoService service = new PedidoService();
        double total = service.calcularTotal(100, 2, TipoCliente.OTRO);
        assertEquals(200, total);
    }

    @Test
    public void testDescuentoAdicional() {
        PedidoService service = new PedidoService();
        double total = service.calcularTotal(100, 6, TipoCliente.REGULAR);
        assertEquals(520, total);
    }
}