package com.dctt.utils;

import net.datafaker.Faker;

/** Dynamic test data. Never hardcode data that another test can change. */
public final class DataGenerator {

    private static final Faker FAKER = new Faker();

    private DataGenerator() {
    }

    public static String firstName() {
        return FAKER.name().firstName();
    }

    public static String lastName() {
        return FAKER.name().lastName();
    }

    public static String email() {
        return FAKER.internet().emailAddress();
    }

    public static String phone() {
        return FAKER.phoneNumber().cellPhone();
    }

    public static int randomInt(int min, int max) {
        return FAKER.number().numberBetween(min, max + 1);
    }
}
