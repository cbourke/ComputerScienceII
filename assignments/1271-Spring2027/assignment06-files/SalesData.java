package com.bgi;

import java.time.LocalDate;
import java.util.UUID;

/**
 * TODO: documentation
 */
public class SalesData {

	/**
	 * Clears all tables of the database of all records.
	 */
	public static void clearDatabase() {
		// TODO: implement
	}

	/**
	 * Method to add a person record to the database with the provided data. The
	 * <code>type</code> will be one of "E", "G", "C" depending on the type
	 * (employee or type of customer).
	 *
	 * @param personUuid
	 * @param type
	 * @param firstName
	 * @param lastName
	 * @param street
	 * @param city
	 * @param state
	 * @param zip
	 * @param country
	 */
	public static void addPerson(UUID personUuid, String type, String firstName, String lastName, String street,
			String city, String state, String zip, String country) {
		// TODO: implement

	}

	/**
	 * Adds an email record corresponding person record corresponding to the
	 * provided <code>personUuid</code>
	 *
	 * @param personUuid
	 * @param email
	 */
	public static void addEmail(UUID personUuid, String email) {
		// TODO: implement

	}

	/**
	 * Adds a store record to the database managed by the person identified by the
	 * given <code>managerUuid</code>.
	 *
	 * @param storeUuid
	 * @param managerUuid
	 * @param street
	 * @param city
	 * @param state
	 * @param zip
	 * @param country
	 */
	public static void addStore(UUID storeUuid, UUID managerUuid, String street, String city, String state, String zip,
			String country) {
		// TODO: implement

	}

	/**
	 * Adds a sales item (product, service, subscription) record to the database
	 * with the given <code>name</code> and <code>basePrice</code>. The type of item
	 * is specified by the <code>type</code> which may be one of "PN", "PU", "PG",
	 * "SV", or "SB". These correspond to new products, used products, gift cards
	 * (for which <code>basePrice</code> will be <code>null</code>), services, and
	 * subscriptions.
	 *
	 * @param itemUuid
	 * @param type
	 * @param name
	 * @param basePrice
	 */
	public static void addItem(UUID itemUuid, String type, String name, Double basePrice) {
		// TODO: implement

	}

	/**
	 * Adds a sales record to the database with the given data.
	 *
	 * @param saleUuid
	 * @param storeUuid
	 * @param customerUuid
	 * @param salesPersonUuid
	 */
	public static void addSale(UUID saleUuid, UUID storeUuid, UUID customerUuid, UUID salesPersonUuid) {
		// TODO: implement

	}

	/**
	 * Adds a particular product (new or used, identified by <code>itemUuid</code>)
	 * to a particular sale record (identified by <code>saleUuid</code>) with the
	 * specified quantity.
	 *
	 * @param saleUuid
	 * @param itemUuid
	 * @param quantity
	 */
	public static void addProductToSale(UUID saleUuid, UUID itemUuid, int quantity) {
		// TODO: implement

	}

	/**
	 * Adds a particular gift card (identified by <code>itemUuid</code>) to a
	 * particular sale record (identified by <code>itemUuid</code>) in the specified
	 * amount.
	 *
	 * @param itemUuid
	 * @param itemUuid
	 * @param amount
	 */
	public static void addGiftCardToSale(UUID saleUuid, UUID itemUuid, double amount) {
		// TODO: implement

	}

	/**
	 * Adds a particular service (identified by <code>itemUuid</code>) to a
	 * particular sale record (identified by <code>saleUuid</code>) which will be
	 * performed by the given employee for the specified number of hours.
	 *
	 * @param saleUuid
	 * @param itemUuid
	 * @param employeeUuid
	 * @param billedHours
	 */
	public static void addServiceToSale(UUID saleUuid, UUID itemUuid, UUID employeeUuid, double billedHours) {
		// TODO: implement

	}

	/**
	 * Adds a particular subscription (identified by <code>itemUuid</code>) to a
	 * particular sale record (identified by <code>saleUuid</code>) which is
	 * effective from the <code>startDate</code> to the <code>endDate</code>
	 * inclusive of both dates.
	 *
	 * @param saleUuid
	 * @param itemUuid
	 * @param startDate
	 * @param endDate
	 */
	public static void addSubscriptionToSale(UUID saleUuid, UUID itemUuid, LocalDate startDate, LocalDate endDate) {
		// TODO: implement

	}

}
