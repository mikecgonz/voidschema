package com.persona.identity;

import java.util.Objects;
import java.util.UUID;

/**
 * A worked example to read before you write {@link Person}.
 *
 * <p>A {@code record} is Java's shortcut for a small immutable value type. The compiler
 * generates the constructor, a {@code value()} getter, {@code equals}, {@code hashCode} and
 * {@code toString} for you. Compare it to a frozen Python dataclass.
 *
 * <p>Wrapping a UUID in its own type means the compiler stops you from passing a project id
 * where a person id is expected. With plain strings or UUIDs it would not.
 */
public record PersonId(UUID value) {

    /** A "compact constructor": runs before the fields are set, so it's the place to validate. */
    public PersonId {
        Objects.requireNonNull(value, "value must not be null");
    }

    /** A static factory method. Callers write {@code PersonId.newId()} instead of new PersonId(...). */
    public static PersonId newId() {
        return new PersonId(UUID.randomUUID());
    }
}
