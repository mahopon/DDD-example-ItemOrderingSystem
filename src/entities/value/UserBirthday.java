package entities.value;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public record UserBirthday(
        LocalDate birthday
) {
    public UserBirthday {
        Objects.requireNonNull(birthday);
        if (Period.between(birthday, LocalDate.now()).getYears() < 16) {
            throw new IllegalArgumentException("Must be 16 years old or older");
        }
    }
}
