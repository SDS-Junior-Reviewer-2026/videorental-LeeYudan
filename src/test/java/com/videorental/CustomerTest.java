package com.videorental;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    public static final String NAME = "Yudan";
    public static final String TITLE = "임시제목";
    Customer customer = new Customer(NAME);
    @Test
    void sample(){
        customer.addRental(new Rental(new Movie("주토피아2", Movie.REGULAR)
                ,10));
        customer.addRental(new Rental(new Movie("헤일메리", Movie.NEW_RELEASE)
                ,20));

        String receipt = customer.statement();
        System.out.println(receipt);
        Assertions.assertEquals("Rental Record for Yudan\n" +
                "\t14.0(주토피아2)\n" +
                "\t60.0(헤일메리)\n" +
                "Amount owed is 74.0\n" +
                "You earned 3 frequent renter pointers",receipt);
    }

    @Test
    public void returnNewCustomer(){
        Assertions.assertNotNull(customer.statement());
    }

    @Test
    public void statementForNoRental(){
        Assertions.assertEquals(customer.statement(),"Rental Record for Yudan\n" +
                "Amount owed is 0.0\n" +
                "You earned 0 frequent renter pointers");
    }

    @Test
    public void statementForRegularMovieRentalForLessThan3Days(){
        customer.addRental(createRental(Movie.REGULAR, 2));

        Assertions.assertEquals(customer.statement(),"Rental Record for Yudan\n" +
                "\t2.0(임시제목)\n" +
                "Amount owed is 2.0\n" +
                "You earned 1 frequent renter pointers");
    }

    @Test
    public void statementForRegularMovieRentalForMoreThan2Days(){
        customer.addRental(createRental(Movie.REGULAR, 2));

        Assertions.assertEquals(customer.statement(),"Rental Record for Yudan\n" +
                "\t2.0(임시제목)\n" +
                "Amount owed is 2.0\n" +
                "You earned 1 frequent renter pointers");
    }

    @Test
    public void statementForNewReleaseMovie(){
        customer.addRental(createRental(Movie.NEW_RELEASE, 1));
        Assertions.assertEquals(customer.statement(),"Rental Record for Yudan\n" +
                "\t3.0(임시제목)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers");
    }

    @Test
    public void statementForChildrensMovieRentalMoreThan3Days(){
        customer.addRental(createRental(Movie.CHILDRENS, 4));

        Assertions.assertEquals(customer.statement(),"Rental Record for Yudan\n" +
                "\t3.0(임시제목)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers");
    }

    @Test
    public void statementForChildrensMovieRentalForLessThan4Days(){
        customer.addRental(createRental(Movie.CHILDRENS, 3));

        Assertions.assertEquals(customer.statement(),"Rental Record for Yudan\n" +
                "\t1.5(임시제목)\n" +
                "Amount owed is 1.5\n" +
                "You earned 1 frequent renter pointers");
    }

    @Test
    public void statementForNewReleaseMovieRentalMoreThan1Day(){
        customer.addRental(createRental(Movie.NEW_RELEASE, 2));

        Assertions.assertEquals(customer.statement(), "Rental Record for Yudan\n" +
                "\t6.0(임시제목)\n" +
                "Amount owed is 6.0\n" +
                "You earned 2 frequent renter pointers");
    }

    @Test
    public void statementForFewMovieRental(){
        customer.addRental(new Rental(new Movie(TITLE, Movie.REGULAR), 1));
        customer.addRental(new Rental(new Movie(TITLE, Movie.NEW_RELEASE), 4));
        customer.addRental(new Rental(new Movie(TITLE, Movie.CHILDRENS), 4));

        Assertions.assertEquals(customer.statement(),"Rental Record for Yudan\n" +
                "\t2.0(임시제목)\n" +
                "\t12.0(임시제목)\n" +
                "\t3.0(임시제목)\n" +
                "Amount owed is 17.0\n" +
                "You earned 4 frequent renter pointers");
    }

    // setPriceCode 사용법 모르겠다


    private static Rental createRental(int priceCode, int daysRented) {
        Movie movie = new Movie(TITLE, priceCode);
        Rental rental = new Rental(movie, daysRented);
        return rental;
    }
}
