# Fitness Class Booking System

## Assumptions

- In-memory store used as per instructions.
- No authentication; users are assumed to be registered and passed as objects.
- Time is compared using system's local time.
- Booking is not allowed for past classes.
- Cancelling within 30 mins of class start is not allowed.

## Features

- Tiered user booking quotas (Platinum: 10, Gold: 5, Silver: 3)
- Booking, waitlisting, cancellation
- Admins can create/cancel classes
- Automatic promotion from waitlist

## Language

- Java 17

## Design

- SOLID principles applied.
- MVC layered.
- Strategy pattern can be extended for dynamic booking rules.