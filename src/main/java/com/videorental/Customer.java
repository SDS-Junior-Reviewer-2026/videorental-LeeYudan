package com.videorental;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Customer {
	private String name;
	private List<Rental> rentals = new ArrayList<>();

	public Customer(String name) {
		this.name = name;
	}

	public void addRental(Rental rental) {
		rentals.add(rental);
	}

	public String getName() {
		return name;
	}

	public String statement() {
		String result = "Rental Record for " + getName() + "\n";
		result += getStatementHeader();
		result += getRentalLineReport();
		result += getStatementFooter();

		return result;
	}

	private String getStatementFooter() {
		return "You earned " + String.valueOf(getFrequentRenterPoints()) + " frequent renter pointers";
	}

	private String getStatementHeader() {
		return "Amount owed is " + String.valueOf(getTotalAmount()) + "\n";
	}

	private String getRentalLineReport() {
		String result = "";
		// determine amounts for each line
		Iterator<Rental> iterator = rentals.iterator();
		while ( iterator.hasNext() ) {
			Rental each = (Rental) iterator.next();
			result += "\t" + String.valueOf(each.getCharge()) + "(" + each.getMovie().getTitle() + ")" + "\n";
		}
		return result;
	}

	private int getFrequentRenterPoints() {
		int frequentRenterPoints = 0;
		for(Rental rental : rentals) {
			frequentRenterPoints += rental.movie.getFrequentRenterPointsFor(rental.getDaysRented());
		}
		return frequentRenterPoints;
	}

	private double getTotalAmount() {
		double totalAmount = 0;
		for(Rental rental : rentals) {
			totalAmount += rental.getCharge();
		}
		return totalAmount;
	}

}