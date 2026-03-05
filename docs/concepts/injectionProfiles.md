Injection Profiles in Gatling

Define how users are injected into your simulation.

Types:

atOnceUsers(n)

rampUsers(n).during(d)

constantUsersPerSec(n).during(d)

Example:
setUp(
  scn.inject(rampUsers(100).during(10.seconds))
)
