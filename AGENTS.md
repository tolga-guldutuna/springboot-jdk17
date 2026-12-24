# Spring Boot JDK 17 example instructions

- Run `./gradlew test` with JDK 17. The Gradle 7.2 wrapper does not support newer JDKs.
- Entities are Kotlin classes and the rest is Java; the build compiles both.
- Tests use embedded H2. Do not add an external database to the test setup.
- `build/`, `out/` and `src/main/generated/` are generated but still tracked. Do not edit them by hand or add new generated files.
- This is a fork. Keep the original attribution.
