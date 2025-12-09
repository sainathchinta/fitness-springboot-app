package service;

import model.FitnessClass;
import model.User;
import storage.DataStore;

import java.time.LocalDateTime;

public class BookingService {
    public boolean bookClass(User user, FitnessClass fitnessClass) {
        if (user.getRemainingBookings() <= 0) {
            System.out.println("Booking limit reached.");
            return false;
        }

        if (fitnessClass.getStartTime().isBefore(LocalDateTime.now())) {
            System.out.println("Cannot book past class.");
            return false;
        }

        boolean added = fitnessClass.addAttendee(user.getId());
        user.decreaseBooking();
        return added;
    }

    public void cancelBooking(User user, FitnessClass fitnessClass) {
        if (LocalDateTime.now().plusMinutes(30).isAfter(fitnessClass.getStartTime())) {
            System.out.println("Cannot cancel booking within 30 minutes of start.");
            return;
        }

        if (fitnessClass.removeAttendee(user.getId())) {
            user.increaseBooking();
            fitnessClass.promoteWaitlistedUser().ifPresent(promotedUserId -> {
                User promotedUser = DataStore.users.get(promotedUserId);
                if (promotedUser != null) {
                    promotedUser.decreaseBooking();
                }
                System.out.println("Promoted waitlisted user: " + promotedUserId);
            });
        } else {
            System.out.println("No such booking found.");
        }
    }
}