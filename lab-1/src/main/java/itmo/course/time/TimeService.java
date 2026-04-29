package itmo.course.time;

import java.time.LocalDate;

public class TimeService {
    private LocalDate currentDate;

    public TimeService(LocalDate startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }

        this.currentDate = startDate;
    }

    public LocalDate getCurrentDate() {
        return currentDate;
    }

    public void advanceOneDay() {
        currentDate = currentDate.plusDays(1);
    }

    public void advanceDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }

        for (int i = 0; i < days; i++) {
            advanceOneDay();
        }
    }
}