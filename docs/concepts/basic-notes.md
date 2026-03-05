
Testing 
    -> Functional Testing
    -> Non Functional Testing
        
## Performance Testing:

    **Aim/Objective:** 
*     1. Verify if server returns successful response (2xx i.e 200 to 299)
*     2. Verify if server is returning valid response body [html/xml/json/yaml etc]
*     3. Verify if server is not returning any 4xx (client side error) / 5xx (server side error)
*     4. Verify if server is not resulting in to redirections i.e 3xx
*     5. Verify if server is meeting the defined SLA (Service Level Agreement) Ex: login API should respond in 200 ms
*     6. Ensure the application meets performance benchmarks (like response time, throughput, CPU/memory usage).
*     7. Identify Performance Bottlenecks
*         Detect issues such as:
*             a. Slow database queries
*             b. Inefficient code
*             c. Memory leaks
*             d. Thread contention
*     8. Check Stability & Reliability
*         a. Ensure the system remains stable over long durations (soak testing).
*         b. Uncover crashes or failures under stress or prolonged use.    
*     9. Assess Scalability
*         a. Verify whether the application can handle increased loads (e.g., more users, larger data sets).
*         b. Helps in capacity planning.
*     10. Benchmark Different Versions
*         Compare the performance of different releases or builds to ensure no regressions.
*     11. Verify if client tool (Gatling) is configured to submit the virtual users request from different OS, Browsers, versions

Performance Testing Types
    1. Response Time Testing:
    2. Load Testing:
    3. Stree Testing:
    4. Endurance / Soak Testing

#### 📊 **Performance Testing Types – Comparison Table**

Type	                        Purpose	Test Focus	                                                                                Typical Outcome	                                                     When to Use
1. Response Time Testing	    Measure how quickly the system responds to a single or minimal request	Speed / Latency	Response time (e.g., in milliseconds or seconds)	                             For user experience validation or API performance
2. Load Testing	                Check system behavior under expected load (e.g., number of users)	Scalability & Throughput	Identifies performance bottlenecks under normal usage	             Before production release to ensure capacity
3. Stress Testing	            Evaluate system behavior under extreme load or resource exhaustion	Stability / Breaking Point	Identifies system limits and how it fails (gracefully or not)        For robustness and disaster readiness
4. Endurance / Soak Testing	    Test system over an extended period with sustained load	Stability Over Time / Memory Leaks	Finds issues like memory leaks, CPU creep, resource depletion	 Before long-term deployments (e.g., SaaS systems)

#### 🧠 Simple Analogy

* Response Time Testing: How fast is a car when you press the accelerator?

* Load Testing: How well does the car perform with 4 passengers on a highway?

* Stress Testing: What happens if you put 20 people and overload the car?

* Endurance Testing: How does the car perform during a 12-hour non-stop drive?

### Performance Testing Metrics

* Connection time: The time taken by the client to establish a valid connection with the server. It is measured in milli-seconds.
* Latency:The time taken by the server to send the 1st packet (1st byte/1st bit) to the client. It is measured in milli-seconds.
* Response time: The time taken by the server to send all packets to the client. It is measured in milli-seconds.
* Latency is a sub-set of response time
* Throughput: The No of client requests that are processed by the server per second. Throughput <Proportional> to Server Hardware
* Throughput: Total weight those cars are carrying per second.
* Hits/sec: Number of cars passing through a toll gate per second.
* Error rate: No of requests server didn't processed / % of errors encountered during testing - errors may be from client / server side
* Size Sent in KB: Size of client requests sent to the server (Size includes size of request URL + Payload + Header Size)
* Size Received in KB: Size of server response sent to the client
* RAM Utilization: This is a server side metric captured during load/stress testing to verify if RAM utilization is reaching max value
* CPU Utilization: This is a server side metric captured during load/stress testing to verify if RAM utilization is reaching max value

#### Performance Testing Types

* * Response Type Testing: The time taken to respond back on a request. It is conducted for 1 user and used as a BaseLine.



## CLIENT - SERVER ARCHITECURE
## CLIENT
* In a typical Client-Server architecture, the client sends requests to the server, which processes these requests and returns responses.
* The client could be a web browser, mobile app, or any application that interacts with the server.
* Examples: Web browsers (Chrome, Firefox), Mobile apps, API clients (Postman, curl), IntelliJ, Gatling are also clients
## SERVER
* The server hosts the application, processes incoming requests, and serves data back to the client.
* Examples of servers: Web servers (Apache, Nginx), Application servers (Tomcat, JBoss), Database servers (MySQL, PostgreSQL)

Client and Server communicates with each other by transfeering the data among them using descriptive language formats
like 
Text - Outdated
HTML - Outdated
XML - Outdated, 10% in Use
JSON - 100 % used - Modern Standard
YMAL - Modern Standard, Used in Configurations

Client - Server in Performance Testing:
* In performance testing, we simulate multiple clients sending requests to the server to evaluate its performance under load.
* The goal is to ensure the server can handle the expected number of concurrent users and requests efficiently.
* Performance testing tools like Gatling act as clients that generate load on the server by simulating multiple virtual users.
* By monitoring server responses, resource utilization, and other metrics, we can assess the server's performance and identify potential bottlenecks or issues.
* Understanding the client-server architecture is crucial for designing effective performance tests that accurately reflect real-world usage scenarios.
* This knowledge helps in configuring the test environment, selecting appropriate test scenarios, and interpreting test results to improve application performance.
* Overall, the client-server model is fundamental to performance testing, as it defines the interaction between users (clients) and the application (server) being tested.

## PROTOCOLS
A Set of Rules/Guidlines/Standards/Regulations that client and server must follow while communicating with each other
Examples of Protocols:
* HTTP/HTTPS, FTP, TCP/IP, SMTP, WebSocket, MQTT, AMQP, DNS, SSH, POP3, IMAP, LDAP etc
* Protocols are standardized rules that define how data is transmitted and communicated between devices in a network.
* They ensure that different systems can understand and interpret the data being exchanged.

### HTTP/HTTPS Protocol
* HyperText Transfer Protocol (HTTP) is the foundation of data communication on the World Wide Web.
* It defines how messages are formatted and transmitted, and how web servers and browsers should respond to various commands.
* HTTPS (HTTP Secure) is the secure version of HTTP, which uses encryption (SSL/TLS) to protect data during transmission.
* HTTP/HTTPS is the most commonly used protocol for web applications and APIs.

### RESTful APIs
* REST (Representational State Transfer) is an architectural style for designing networked applications.
* RESTful APIs use HTTP/HTTPS protocols to perform CRUD (Create, Read, Update, Delete) operations on resources.
* They are stateless, meaning each request from a client to a server must contain all the information needed to understand and process the request.
* RESTful APIs are widely used for web services and are a common focus in performance testing.

### SOAP APIs
*  SOAP (Simple Object Access Protocol) is a protocol for exchanging structured information in web services.
*  It relies on XML for message format and typically uses HTTP/HTTPS for transmission.
*  SOAP APIs are more rigid and have a defined contract (WSDL) compared to RESTful APIs.
*  They are often used in enterprise applications and legacy systems.

### HTTP Methods
*  GET: Retrieve data from the server.
*  POST: Send data to the server to create a new resource.
*  PUT: Update an existing resource on the server.
*  DELETE: Remove a resource from the server.
*  PATCH: Partially update an existing resource on the server.
*  HEAD: Retrieve metadata (headers) for a resource without the response body.
*  OPTIONS: Retrieve supported HTTP methods for a resource.
*  TRACE: Echo the received request for diagnostic purposes.
*  CONNECT: Establish a tunnel to the server (commonly used for HTTPS).

##  Request and Response Cycle
*  1. Client sends an HTTP request to the server.
*  2. Server processes the request and generates an HTTP response.
*  3. Client receives the response and processes the data.
*  Example of HTTP Request:
  *  GET /api/users HTTP/1.1
    *  Host: example.com
    *  Accept: application/json
*  Example of HTTP Response:
  *  HTTP/1.1 200 OK
  *  Content-Type: application/json

### Request Headers
*  Headers provide additional information about the request.
*  Common Request Headers:
*  User-Agent: Identifies the client software making the request (e.g., browser type).
*  Connection: Controls whether the network connection stays open after the current transaction (e.g., keep-alive).
*  Content-Type: Specifies the media type of the request body (e.g., application/json). (Client tells server what format it is sending data in)
*  Accept: Specifies the media types that the client can process (e.g., application/json). (Server responds with provided format to client)
*  Authorization: Contains credentials for authenticating the client (e.g., Bearer token).
*  Host: Specifies the domain name of the server (e.g., example.com).
*  Accept-Language: Specifies the preferred languages for the response (e.g., en-US).

### Response Headers
* Headers provide additional information about the response.
* Common Response Headers:
* Content-Type: Specifies the media type of the response body (e.g., application/json).
* Content-Length: Indicates the size of the response body in bytes.
* Cache-Control: Directives for caching mechanisms (e.g., no-cache, max-age).
* Set-Cookie: Sets cookies on the client for session management.
* Connection: Controls whether the network connection stays open after the current transaction (e.g., keep-alive).
* Server: Identifies the server software handling the request (e.g., Apache, Nginx). (where server is hosted)

### Response Status Codes
*  Status codes indicate the result of the HTTP request.
* Common Status Code Categories:
* 1xx (Informational): Request received, continuing process. (1xx: 100 - 199)
* 2xx (Success): Request successfully received, understood, and accepted. (200 - 299)
* 3xx (Redirection): Further action needed to complete the request. (300 - 399)
* 4xx (Client Error): Request contains bad syntax or cannot be fulfilled. (400 - 499)
* 5xx (Server Error): Server failed to fulfill a valid request. (500 - 599)
#### Common Status Codes:
* 200 OK: Request succeeded.
* 201 Created: Resource successfully created.
* 204 No Content: Request succeeded, no content to return.
* 
* 301 Moved Permanently: Resource has been permanently moved to a new URL.
* 302 Found: Resource temporarily located at a different URL.
* 
* 400 Bad Request: Malformed request syntax.
* 401 Unauthorized: Authentication required.
* 403 Forbidden: Server refuses to fulfill the request.
* 404 Not Found: Resource not found.
* 
* 500 Internal Server Error: Generic server error.
* 502 Bad Gateway: Invalid response from upstream server.
* 503 Service Unavailable: Server currently unable to handle the request.
* 504 Gateway Timeout: Upstream server failed to send a request in time.


# During Performance Testing, please stick to the below rules
* Performance Testing is a *Positive Testing.* So always test the positive scenarios first
* If the response code =2xx then the TC = Pass
* if the response code =4xx/5xx/3xx then the TC = Fail
* If the response body is empty or not as per the expected format then TC = Fail
* If the response time is within the defined SLA limits then TC = Pass else Fail
* If any functional errors are observed in the response body then TC = Fail
* If any performance errors are observed in the response like **high response time, high throughput, high CPU/RAM utilization** then TC = Fail
---

# API EVOLUTION OVER THE YEARS | API SYNTAX | 3 TIER ARCHITECTURE
API - Application Programming Interface
* It is an interface/component that allows two applications to communicate with each other
* It defines the methods and data formats that applications can use to request and exchange information
An API always facilities between a producer application and a consumer application
* Producer = application that developed the API Interface/code
* Ex: backend application, middle application, business service layer application, microservice, database service etc
* Consumer = application that is consuming the API Interface/code
* Ex: frontend application, mobile app, another microservice etc

![3-tier-api-architecure.png](images/3-tier-api-architecure.png)

🔄 End-to-End Flow (Consumer → Producer → Data)
1. Consumer sends API request
2. Producer validates & processes
3. Producer calls Data layer
4. Data layer returns result
5. Producer sends response
6. Consumer consumes response

## API Evolution Over the Years
* SOAP (Simple Object Access Protocol) - 1990s
* REST (Representational State Transfer) - 2000s
* GraphQL - 2015
* gRPC - 2015
* WebSockets - 2011
* Serverless APIs - Late 2010s
* Async APIs - 2010s
* Event-Driven APIs - 2010s
* Streaming APIs - 2010s
* Hypermedia APIs - 2000s
* OpenAPI/Swagger - 2010s
* API Gateways - 2010s
* Microservices Architecture - 2010s
* API Management Platforms - 2010s
## API Syntax
* An API syntax defines how requests and responses are structured and formatted.
* Common API Syntax Formats:
* JSON (JavaScript Object Notation)
* XML (eXtensible Markup Language)
* YAML (YAML Ain't Markup Language)
---
## XML vs SOAP vs REST vs GraphQL APIs (QA Perspective)

| Feature | XML API | SOAP API | REST API | GraphQL API |
|--------|---------|----------|----------|-------------|
| API Type | Data format–based | Protocol-based | Architectural style | Query language–based |
| Data Format | XML only | XML only | JSON (mostly), XML | JSON |
| Transport Protocol | Any (HTTP, FTP) | HTTP, SMTP | HTTP/HTTPS | HTTP |
| Request Structure | Custom XML | Strict XML envelope | Simple HTTP methods | Single endpoint with query |
| HTTP Methods | Not mandatory | Mostly POST | GET, POST, PUT, DELETE | POST (mostly) |
| Schema Definition | Optional | Mandatory (WSDL) | Optional (OpenAPI/Swagger) | Mandatory (Schema) |
| Response Control | Fixed | Fixed | Fixed per endpoint | Client-controlled |
| Payload Size | Large | Very large (verbose) | Lightweight | Optimized |
| State | Stateless | Stateless | Stateless | Stateless |
| Caching Support | No | No | Yes | Limited |
| Security | Custom | WS-Security | OAuth, JWT | OAuth, JWT |
| Error Handling | Custom | Standard Faults | HTTP status codes | Error object |
| Performance | Low | Slow | Fast | Fast (but complex queries) |

### API Syntax
* httpMethod + protocol + baseURL + endpoint + queryParams + requestHeaders + requestBody + authorization
* Example:
* POST + HTTPS + https://api.example.com + /v1/users + ?active=true + {Content-Type: application/json} + { "name": "John", "age": 30 } + Bearer token123