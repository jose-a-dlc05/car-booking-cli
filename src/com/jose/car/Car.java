package car;

import java.util.UUID;
import java.math.BigDecimal;



public class Car {
    private final UUID id;
    private final String regNumber;
    private BigDecimal rentalPricePerDay;
    private final Brand brand;
    private final boolean isElectric;

    public Car(String regNumber, BigDecimal rentalPricePerDay, Brand brand, boolean isElectric) {
        this.id = UUID.randomUUID();
        this.regNumber = regNumber;
        this.rentalPricePerDay = rentalPricePerDay;
        this.brand = brand;
        this.isElectric = isElectric;
    }

    public UUID getId() {
        return id;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public BigDecimal getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public Brand getBrand() {
        return brand;
    }

    public boolean isElectric() {
        return isElectric;
    }
}
