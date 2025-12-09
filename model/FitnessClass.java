package model;

import enums.ClassType;

import java.time.LocalDateTime;
import java.util.*;

public class FitnessClass {
    private final String id;
    private final ClassType type;
    private final LocalDateTime startTime;
    private final int capacity;
    private final Set<String> attendees = new HashSet<>();
    private final Queue<String> waitlist = new LinkedList<>();

    public FitnessClass(String id, ClassType type, LocalDateTime startTime, int capacity) {
        this.id = id;
        this.type = type;
        this.startTime = startTime;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public ClassType getType() { return type; }
    public LocalDateTime getStartTime() { return startTime; }

    public boolean isFull() {
        return attendees.size() >= capacity;
    }

    public boolean addAttendee(String userId) {
        if (!isFull()) {
            attendees.add(userId);
            return true;
        } else {
            waitlist.offer(userId);
            return false;
        }
    }

    public boolean removeAttendee(String userId) {
        if (attendees.remove(userId)) {
            return true;
        }
        return waitlist.remove(userId);
    }

    public Optional<String> promoteWaitlistedUser() {
        if (!waitlist.isEmpty() && !isFull()) {
            String nextUser = waitlist.poll();
            attendees.add(nextUser);
            return Optional.of(nextUser);
        }
        return Optional.empty();
    }
}