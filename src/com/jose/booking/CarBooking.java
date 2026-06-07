package booking;

import car.Car;
import user.User;

import java.util.UUID;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

public class CarBooking {
    private final UUID id;
    private User user;
    private Car car;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal price;
    private BookingStatus status;

    public CarBooking(User user, Car car, LocalDate startDate, LocalDate endDate, BookingStatus status) {
        this.user = user;
        this.car = car;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Car getCar() {
        return car;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public BigDecimal getPrice() {
        BigDecimal daysRented = BigDecimal.valueOf(ChronoUnit.DAYS.between(startDate, endDate));
        return daysRented.multiply(car.getRentalPricePerDay());
    }

    public BookingStatus getStatus() {
        return status;
    }
}
