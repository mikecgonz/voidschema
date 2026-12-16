package com.persona.identity;

import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;
import org.junit.jupiter.api.Test;

/** A passing example test, so you can see what a green run looks like. */
class PersonIdTest {

    @Test
    void newIdsAreUnique() {
        assertNotEquals(PersonId.newId(), PersonId.newId());
    }

    @Test
    void idsWithTheSameUuidAreEqual() {
        UUID uuid = UUID.randomUUID();
        assertEquals(new PersonId(uuid), new PersonId(uuid));
    }

    @Test
    void rejectsNull() {
        assertThrows(NullPointerException.class, () -> new PersonId(null));
    }
}
