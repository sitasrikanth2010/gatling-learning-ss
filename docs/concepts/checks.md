Checks in Gatling

Checks validate that a response contains expected data.

Common Checks:

status.is(200)

jsonPath("$.id").exists

regex("some-regex")

Example:
.check(status.is(200), jsonPath("$.id").saveAs("userId"))
