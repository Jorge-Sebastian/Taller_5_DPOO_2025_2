package uniandes.dpoo.hamburguesas.tests;

import uniandes.dpoo.hamburguesas.mundo.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.*;
import java.io.*;

class PedidoTest {

  @TempDir Path tmp;

  private Pedido pedido;

  @BeforeEach
  void setup() {
    pedido = new Pedido("Jorge", "Cra 123 #45-67");
  }

  @Test
  void agregaItemsYCobraIVA19YGeneraTexto() {
    pedido.agregarProducto(new ProductoMenu("Hamburguesa", 12000));
    pedido.agregarProducto(new ProductoMenu("Papas", 6000));
    int neto = 18000;
    int iva = (int) Math.round(neto * 0.19);
    int total = neto + iva;

    String factura = pedido.generarTextoFactura();
    assertTrue(factura.contains("Hamburguesa"));
    assertTrue(factura.contains("Papas"));
    assertTrue(factura.contains("IVA"));
    assertTrue(factura.contains(String.valueOf(iva)));
    assertTrue(factura.contains(String.valueOf(total)));
  }

  @Test
  void guardarFacturaCreaArchivoConId() throws Exception {
    // redirige la ruta de salida en el pedido si la clase lo permite; si no, temporalmente cambia working dir
    int id = pedido.getIdPedido(); // asume existe
    Path destino = tmp.resolve("facturas");
    Files.createDirectories(destino);
    pedido.setDirectorioFacturas(destino.toFile()); // si existe un setter; si no, adapta

    File archivo = pedido.guardarFactura();
    assertTrue(archivo.exists());
    assertTrue(archivo.getName().contains(id));

    String contenido = Files.readString(archivo.toPath());
    assertTrue(contenido.contains("IVA"));
  }

  @Test
  void noPermitirCerrarPedidoVacio() {
    assertThrows(IllegalStateException.class, () -> pedido.cerrarYGuardar());
  }
}

