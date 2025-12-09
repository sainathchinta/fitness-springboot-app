package controller;

import enums.ClassType;
import enums.Tier;
import model.FitnessClass;
import model.User;
import service.BookingService;
import service.ClassService;
import service.UserService;

import java.time.LocalDateTime;

public class FitnessApp {
    public static void run() {
        UserService userService = new UserService();
        ClassService classService = new ClassService();
        BookingService bookingService = new BookingService();

        User alice = userService.registerUser("u1", "Alice", Tier.GOLD);
        User bob = userService.registerUser("u2", "Bob", Tier.SILVER);

        FitnessClass yogaClass = classService.createClass("c1", ClassType.YOGA, LocalDateTime.now().plusHours(2), 1);

        System.out.println("Booking Alice:");
        bookingService.bookClass(alice, yogaClass);

        System.out.println("Booking Bob:");
        bookingService.bookClass(bob, yogaClass);  // Should be waitlisted

        System.out.println("Cancelling Alice:");
        bookingService.cancelBooking(alice, yogaClass);  // Bob should be promoted
    }
}