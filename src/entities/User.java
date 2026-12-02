package entities;

import entities.value.UserBirthday;
import entities.value.UserName;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class User {
    private final UUID id;
    private UserName name;
    private final UserBirthday birthday;
    private final Instant createdAt;
    private Instant modifiedAt;

    public User(UserName name, UserBirthday birthday) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.birthday = birthday;
        this.createdAt = Instant.now();
        this.modifiedAt = Instant.now();
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name=" + name +
                ", birthday=" + birthday +
                ", createdAt=" + createdAt +
                ", modifiedAt=" + modifiedAt +
                '}';
    }

    public void changeName(UserName newName) {
        this.name = Objects.requireNonNull(name);
        this.modifiedAt = Instant.now();
    }
}
