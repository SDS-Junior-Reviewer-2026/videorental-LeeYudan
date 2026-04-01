package com.videorental;

public abstract class Movie {
	public static final int CHILDRENS = 2;
	public static final int REGULAR = 0;
	public static final int NEW_RELEASE = 1;
	private final RegularMovie regularMovie = new RegularMovie(getTitle());
	private final NewReleaseMovie newReleaseMovie = new NewReleaseMovie(getTitle());
	private final ChildrenMovie childrenMovie = new ChildrenMovie(getTitle());

	private String title;
	private int priceCode;

	public Movie(String title, int priceCode) {
		this.title = title;
		this.priceCode = priceCode;
	}

	public int getPriceCode() {
		return priceCode;
	}

	public void setPriceCode(int arg) {
		priceCode = arg;
	}

	public String getTitle() {
		return title;
	}

    abstract double getChargeFor(int daysRented);

	abstract int getFrequentRenterPointsFor(int daysRented);

}