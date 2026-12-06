# Unit Testing

[`AppTest.java`](../../src/test/java/com/devops/AppTest.java) contains eight JUnit 5 tests covering greeting output, port precedence/defaults, the HTTP root response, and 404 handling.

The current `mvn -B verify` run reported 8 tests, 0 failures, 0 errors, and 0 skipped. JaCoCo reported 23 of 66 lines and 2 of 12 branches covered. These figures describe the current suite; they do not prove database integration or CRUD behavior.
