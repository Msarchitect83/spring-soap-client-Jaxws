package com.example.soapproxy.service;


import com.example.soapproxy.entity.CalculationLog;
import com.example.soapproxy.repository.CalculationLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SoapProxyService {

    private final CalculatorClient calculatorClient;
    private final CalculationLogRepository repository;

    public int processAdd(int a, int b) throws Exception {

        // SOAP Call
        int result = calculatorClient.add(a, b);

        // Log and store in DB
        CalculationLog log = CalculationLog.builder()
                .inputA(a)
                .inputB(b)
                .result(result)
                .requestXml("SOAP Request XML captured here")
                .responseXml("SOAP Response XML captured here")
                .build();

        repository.save(log);

        return result;
    }
}

