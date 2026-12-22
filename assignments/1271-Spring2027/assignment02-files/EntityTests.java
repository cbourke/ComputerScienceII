package com.bgi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.UUID;

/**
 * JUnit test suite for the system.
 */
public class EntityTests {

	public static final double TOLERANCE = 0.001;

	/**
	 * Creates an instance of a (new) product and tests if
	 * its cost and tax calculations are correct.
	 *
	 * TODO: finish implementation
	 */
	@Test
	public void testNewProduct01() {


		//data values
		UUID uuid = UUID.fromString("7a9e2c41-6d83-4f15-a2b7-9c5e1d8f3046");
		String name = "PlayStation 5 Digital Edition";
		double retailPrice = 399.99;
		int quantity = 1;

		//1. Create an instance of equipment with the data values

		//2. Establish the expected cost and tax (rounded to nearest cent)
		double expectedCost = 399.99;
		double expectedTax = 25.68;
		double expectedTotal = 425.67;

		//3. Invoke methods to determine the cost/tax:
		double actualCost = 0.0;
		double actualTax = 0.0;
		double actualTotal = 0.0;
		//be sure to test your string representation as well
		String s = null;

		//4. Use assertEquals with the TOLERANCE to compare:
		assertEquals(expectedCost, actualCost, TOLERANCE);
		assertEquals(expectedTax, actualTax, TOLERANCE);
		assertEquals(expectedTotal, actualTotal, TOLERANCE);
		// ensure that the string representation contains necessary elements
		//TODO: add any other elements that should be in *your* string representation
		assertTrue(s.contains(name));

	}

	//TODO: add additional test methods for other all other types as required in the handout


}
