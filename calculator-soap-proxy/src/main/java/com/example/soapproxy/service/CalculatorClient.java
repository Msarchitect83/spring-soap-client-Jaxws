package com.example.soapproxy.service;

import com.example.soapproxy.wsdl.Add;
import com.example.soapproxy.wsdl.AddResponse;
import jakarta.xml.bind.JAXBElement;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

@Service
@RequiredArgsConstructor
public class CalculatorClient {

    private static final Logger log = LoggerFactory.getLogger(CalculatorClient.class);

    private final WebServiceTemplate template;

    public int add(int a, int b) {

        Add request = new Add();
        request.setIntA(a);
        request.setIntB(b);

        log.info("Sending SOAP Request: Add({}, {})", a, b);

        AddResponse response = (AddResponse) template.marshalSendAndReceive(request);

        log.info("Received SOAP Response: {}", response.getAddResult());

        return response.getAddResult();
    }
}

