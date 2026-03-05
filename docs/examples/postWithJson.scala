class PostWithJson extends Simulation {
  val httpProtocol = http.baseUrl("https://example.com")

  val scn = scenario("Post JSON")
    .exec(http("Post Request")
      .post("/api")
      .body(StringBody("""{"key": "value"}""")).asJson
      .check(status.is(201)))

  setUp(scn.inject(atOnceUsers(5)).protocols(httpProtocol))
}
