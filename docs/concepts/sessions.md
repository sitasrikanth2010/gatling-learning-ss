Sessions in Gatling

Sessions hold state between requests (e.g., saved variables).

Set and Get Values:

.saveAs("varName")

session("varName").as[String]

Example:
.check(jsonPath("$.token").saveAs("authToken"))
.exec(session => {
  println(session("authToken").as[String])
  session
})
