# Persona

A social network where a verified person stays constant while opening interest personas and
projects. Phase 1 is plain Java with JUnit tests and no framework or database: the domain model,
built one OOP concept at a time.

## Running it

From this folder (`projects/personas`):

```bash
./gradlew test      # compile everything and run all tests (first run downloads Gradle, ~1 min)
java Hello.java     # single-file programs still work for quick experiments
```

In VS Code with the Extension Pack for Java, open this folder and use the Testing sidebar
(the flask icon) to run single tests.

## Layout

```
src/main/java/com/persona/
  identity/     2. Person, PersonId            classes, encapsulation, validation
  persona/      3. Persona (owned by a Person) composition over inheritance
  project/      4. Project, Visibility         interfaces, polymorphism
  connection/   5. Friendship, PersonaFollow   equals/hashCode, state changes
  access/       6. "can viewer X see Y?"       putting it together
  feed/         7. what a viewer sees
src/test/java/com/persona/...                  JUnit 5 tests mirror the same packages
```

Connection model: friendship is mutual and between Persons. Friending someone follows all of
their personas by default, and you can unfollow any one of them. Non-friends can follow public
personas.

## Exercise 1: `Person`

Read `PersonId.java` first: it's a finished example of a record and of validating in a constructor.
Then write `identity/Person.java`.

Rules:
- A new Person gets a fresh `PersonId` (use `PersonId.newId()`).
- `displayName` is trimmed. It's required: null, empty or blank throws `IllegalArgumentException`.
  After trimming it must be at most 50 characters.
- A new Person is not verified. `markVerified()` makes them verified. There is no way to unverify.
- `rename(...)` follows the same rules as the constructor, and a failed rename leaves the old name.
- Two Person objects are equal only if their ids are equal. Same name does not mean same person.
  Override both `equals` and `hashCode`, based on id only.

Steps:
1. Delete the `@Disabled` line in `src/test/java/com/persona/identity/PersonTest.java`.
2. Run `./gradlew test` and watch everything fail.
3. Make the tests pass one at a time.
4. Push, and ask for a review.

Things to think about (we'll discuss them in the review):
- Which fields should be `final`, and why can't they all be?
- Where should the name validation live so the constructor and `rename` don't duplicate it?
- Why is there a `markVerified()` method instead of a `setVerified(boolean)` setter?
- In Python you'd write `self.name = name`. What stops other code from changing your fields here?
