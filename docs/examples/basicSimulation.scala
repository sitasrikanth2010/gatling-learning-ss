class BasicSimulation extends Simulation {
  val httpProtocol = http.baseUrl("https://example.com")

  val scn = scenario("Basic Scenario")
    .exec(http("Get Homepage").get("/"))

  setUp(scn.inject(atOnceUsers(1)).protocols(httpProtocol))
}
