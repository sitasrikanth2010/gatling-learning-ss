Feeders in Gatling

Feeders provide dynamic data to your simulations.

Types of Feeders:

csv("file.csv")

jsonFile("file.json")

jdbcFeeder (database source)

Modes:

.random

.circular

.queue

Example:

val feeder = csv("users.csv").random
.exec(http("Request").get("/api").feed(feeder))
