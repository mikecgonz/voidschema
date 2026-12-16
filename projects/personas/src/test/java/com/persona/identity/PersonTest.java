package com.persona.identity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** The spec for Exercise 1. Remove @Disabled when you start, then make these pass. */
@Disabled("Exercise 1: remove this line when you start writing Person")
class PersonTest {

    @Test
    void newPersonHasAnIdAndTrimmedName() {
        Person p = new Person("  Mike  ");
        assertNotNull(p.id());
        assertEquals("Mike", p.displayName());
    }

    @Test
    void newPersonIsNotVerified() {
        assertFalse(new Person("Mike").isVerified());
    }

    @Test
    void markVerifiedSetsVerified() {
        Person p = new Person("Mike");
        p.markVerified();
        assertTrue(p.isVerified());
    }

    @Test
    void rejectsNullOrBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Person(null));
        assertThrows(IllegalArgumentException.class, () -> new Person("   "));
    }

    @Test
    void rejectsNameLongerThan50Characters() {
        assertThrows(IllegalArgumentException.class, () -> new Person("x".repeat(51)));
        assertDoesNotThrow(() -> new Person("x".repeat(50)));
    }

    @Test
    void renameUsesTheSameRules() {
        Person p = new Person("Mike");
        p.rename("  Michael ");
        assertEquals("Michael", p.displayName());
        assertThrows(IllegalArgumentException.class, () -> p.rename(""));
        assertEquals("Michael", p.displayName(), "a failed rename must not change the name");
    }

    @Test
    void twoPeopleWithTheSameNameAreDifferentPeople() {
        assertNotEquals(new Person("Mike"), new Person("Mike"));
    }

    @Test
    void aPersonEqualsItselfAfterRenaming() {
        Person p = new Person("Mike");
        int hashBefore = p.hashCode();
        p.rename("Michael");
        assertEquals(p, p);
        assertEquals(hashBefore, p.hashCode(), "hashCode must depend on id only");
    }
}
