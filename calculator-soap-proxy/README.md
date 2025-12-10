Calculator SOAP Proxy - Spring Boot (3.5.x)

This project is a working scaffold that:
- Accepts SOAP Add requests at /ws (Spring-WS)
- Validates inbound XML against XSD (src/main/resources/xsd/calculator.xsd)
- Forwards request to the public calculator service (http://www.dneonline.com/calculator.asmx)
- Logs inbound/outbound xml into H2 DB (entities LoggedMessage)
- Stores calculation results into H2 via JPA (CalculationResult)

Upstream WSDL used: http://www.dneonline.com/calculator.asmx?WSDL
Source: DNE Online calculator sample WSDL.
