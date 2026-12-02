package entities.value;

import java.util.Objects;

public record UserName(String name) {
    public UserName {
        Objects.requireNonNull(name);

        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }
}
