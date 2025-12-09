package enums;

public enum Tier {
    PLATINUM(10),
    GOLD(5),
    SILVER(3);

    private final int limit;

    Tier(int limit) {
        this.limit = limit;
    }

    public int getLimit() {
        return limit;
    }
}