package com.bgi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * JUnit test suite for the system.
 */
public class SalesTests {

	public static final double TOLERANCE = 0.001;


	/**
	 * Tests the subtotal, tax total and grand total values of a sale.
	 *
	 */
	@Test
	public void testSale01() {

		//1. Create test instances 3 different types of items
		//   You may reuse the instances from your EntityTests test suite
		//2. Create an instance of your invoice and add these 3 items to it
		//3. Calculate and compare the values to the expected values.

		double expectedSubtotal = 0;
		double expectedTaxTotal = 0;
		double expectedGrandTotal = 0;

		//Call your invoice's methods to get these values
		double actualSubtotal = 0;
		double actualTaxTotal = 0;
		double actualGrandTotal = 0;
		String str = null;

		//4. Use assertEquals with the TOLERANCE to compare:
		assertEquals(expectedSubtotal, actualSubtotal, TOLERANCE);
		assertEquals(expectedTaxTotal, actualTaxTotal, TOLERANCE);
		assertEquals(expectedGrandTotal, actualGrandTotal, TOLERANCE);
		//TODO: ensure that the string representation contains necessary elements
		assertTrue(str.contains("Invoice"));


	}

	//TODO: add additional test methods as required in the handout



}
