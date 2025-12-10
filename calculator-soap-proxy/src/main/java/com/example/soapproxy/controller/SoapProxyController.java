package com.example.soapproxy.controller;

import com.example.soapproxy.service.SoapProxyService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

    @RestController
    @RequestMapping("/api/calculator")
    public class SoapProxyController {

        private final SoapProxyService service;

        @Autowired
        public SoapProxyController(SoapProxyService service) {
            this.service = service;
        }
}
