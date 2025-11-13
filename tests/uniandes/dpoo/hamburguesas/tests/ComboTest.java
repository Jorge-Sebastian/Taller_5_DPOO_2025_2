package uniandes.dpoo.hamburguesas.tests;

import uniandes.dpoo.hamburguesas.mundo.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class ComboTest {
  @Test
  void calculaPrecioConDescuento() {
    ProductoMenu ham = new ProductoMenu("Hamburguesa", 12000);
    ProductoMenu papas = new ProductoMenu("Papas", 6000);
    Combo combo = new Combo("Combo 7%", 0.07, ham, papas);
    int suma = 12000 + 6000;
    int esperado = (int) Math.round(suma * (1.0 - 0.07));
    assertEquals(esperado, combo.getPrecio());
  }

  @Test
  void comboNoAceptaAjustes() {
    ProductoMenu ham = new ProductoMenu("Hamburguesa", 12000);
    Combo combo = new Combo("Combo 7%", 0.07, ham);
    Ingrediente queso = new Ingrediente("Queso", 1500);
    assertThrows(UnsupportedOperationException.class, () -> combo.agregarIngrediente(queso));
  }
}

