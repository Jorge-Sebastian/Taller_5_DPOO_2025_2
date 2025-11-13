package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
	
	@Test
	void crearProductoCOnNombreYPrecio() {
		ProductoMenu p = new ProductoMenu("Hamburguesa sencilla", 12000);
		assertEquals("Hamburguesa sencilla", p.getNombre());
		assertEquals(1200, p.getPrecio());
		
	}
	
	@Test
	void toStrinIncluyeNombreYPrecio() {
		ProductoMenu p = new ProductoMenu("Papas Medianas", 6000);
		String s = p.toString();
		assertTrue(s.contains("Papas Medianas"));
		assertTrue(s.contains("6000"));
		
	}
	
	@Test
	void precioNoNegativo() {
		assertThrows(IllegalArgumentException.class, () -> new ProductoMenu("Eroor", -1));
		
	}
	
	@Test
	void igualdadPorNombreYPrecio() {
		ProductoMenu a = new ProductoMenu("Agua", 3000);
		ProductoMenu b = new ProductoMenu("Agua", 3000);
		assertEquals(a, b);
		assertEquals(a.hashCode(), b.hashCode());
		
	}
}
