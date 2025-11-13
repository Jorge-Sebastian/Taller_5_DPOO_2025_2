package uniandes.dpoo.hamburguesas.tests;

import uniandes.dpoo.hamburguesas.mundo.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;

public class ProductoAjustadoTest {
	
	private ProductoMenu base;
	private Ingrediente queso, tomate;
	
	@BeforeEach
	void setup() {
		base = new ProductoMenu("Hamburguesa sencilla", 12000);
		queso = new Ingrediente("Queso", 1500);
		tomate = new Ingrediente("Tomate", 800);
	}
	
	@Test
	void agregarIngredientesSumaCosto() {
		ProductoAjustado pa = new ProductoAjustado(base);
		pa.agregarIngrediente(queso);
		pa.agregarIngrediente(tomate);
		assertEquals(1200 + 1500 + 800, pa.getPrecio());
		
	}
	
	@Test
	void quitarIngredienteNoDescuenta() {
		ProductoAjustado pa = new ProductoAjustado(base);
		pa.quitarIngrediente(tomate);
		assertEquals(1200, pa.getPrecio());
	}
	
	@Test
	void noSePermitenAjustesSobreCombo() {
		Combo combo = comboBasico(); // construye un combo con productos base
		assertThrows(UnsupportedOperationException.class, () -> new ProductoAjustado(combo));
		
	}
	
	//helper para armar un combo omo ejemplo
	private Combo comboBasico() {
		ProductoMenu ham = new ProductoMenu("Hamburguesa Sencilla", 12000);
		ProductoMenu papas = new ProductoMenu("Papas Medianas", 6000);
		return new Combo("Combo 7%", 0.07, ham, papas);
	}
}
