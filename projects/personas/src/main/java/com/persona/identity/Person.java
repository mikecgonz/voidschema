package com.persona.identity;

public final class Person {

    private final PersonId id;
    private String displayName;
    private boolean verified;
    
    public Person(String displayName) {
        this.id = PersonId.newId();
        this.displayName = validName(displayName);
        this.verified = false;
    }

    public PersonId id() {
        return this.id;
    }

    public String displayName() {
        return this.displayName;
    }

    public boolean isVerified() {
        return this.verified;
    }

    public void markVerified() {
        this.verified = true;
    }

    public void rename(String newDisplayName) {
        this.displayName = validName(newDisplayName);
    }
    private static String validName(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("name cannot be blank");
        }
        if (trimmed.length() > 50) {
            throw new IllegalArgumentException("name cannot be longer than 50 characters");
        }
        return trimmed;
}
@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id.equals(person.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}


