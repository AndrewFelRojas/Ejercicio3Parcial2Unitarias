package Test;
import Ejercicio.Order;
import Ejercicio.Subclase1.StandardOrder;
import Ejercicio.Subclase2.ExpressOrder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestOrder {
	//atributos
	private Order expressOrder;
	private Order standardOrder;
	//configuracion
	@BeforeEach
	public void setUp() {
		expressOrder = new ExpressOrder("Cliente1", 100.0, 1.05);
		standardOrder = new StandardOrder("Cliente2", 100.0);
}
	@AfterEach
	public void tearDown() {
		expressOrder = null;
		standardOrder = null;
	}
	//polimorfismo:
	// Probar que calcular el total de ambas orders usando la referencia de la superclase Order funciona correctamente
	@Test
	public void testPolymorphismCalculateTotal() {
		Order[] orders = {expressOrder, standardOrder};
		double expressTotal = orders[0].calculateTotal();
		double standardTotal = orders[1].calculateTotal();
		assertEquals(106.05, expressTotal);
		assertEquals(105.0, standardTotal);
		assertNotEquals(expressTotal, standardTotal);
	}
	//excepciones:
	// Probar que crear una orden con amount ≤ 0 y expressFee < 0 en ExpressOrder lanza IllegalArgumentException
	@Test
	public void testExceptions() {
		assertThrows(IllegalArgumentException.class, () -> {
			new StandardOrder("Cliente3", 0);// amount ≤ 0
			});
		assertThrows(IllegalArgumentException.class, () -> {
			new ExpressOrder("Cliente4", 100.0, -5.0);// expressFee < 0
			});
		}
	//invariantes:
	//Probar que dos StandardOrder con mismos datos generan el mismo total
	@Test
	public void testInvariantsAndConsistency() {
		StandardOrder StandardOrder1 = new StandardOrder("Cliente5", 200.0);
		StandardOrder StandardOrder2 = new StandardOrder("Cliente5", 200.0);
		double total1 = StandardOrder1.calculateTotal();
		double total2 = StandardOrder2.calculateTotal();
		assertTrue(total1 > StandardOrder1.getAmount());
		assertTrue(total2 > StandardOrder2.getAmount());
		assertEquals(total1, total2);
	}
}
		
