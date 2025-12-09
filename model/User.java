package model;

import enums.Tier;

public class User {
    private final String id;
    private final String name;
    private final Tier tier;
    private int remainingBookings;

    public User(String id, String name, Tier tier) {
        this.id = id;
        this.name = name;
        this.tier = tier;
        this.remainingBookings = tier.getLimit();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Tier getTier() { return tier; }

    public int getRemainingBookings() { return remainingBookings; }
    public void decreaseBooking() { remainingBookings--; }
    public void increaseBooking() { remainingBookings++; }
}