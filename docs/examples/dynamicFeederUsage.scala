val feeder = Iterator.continually(Map("id" -> java.util.UUID.randomUUID.toString))

class DynamicFeeder extends Simulation {
  val httpProtocol = http.baseUrl("https://example.com")

  val scn = scenario("Dynamic Feeder")
    .feed(feeder)
    .exec(http("Dynamic ID Request").get("/user/${id}"))

  setUp(scn.inject(atOnceUsers(10)).protocols(httpProtocol))
}
