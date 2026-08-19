package com.company.shipment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;


@RestController
public class SecurityTestController {

    @GetMapping("/security-test")
    public String securityTest(Authentication authentication){
        System.out.println("AUTHENTICATION = " + authentication);

        return "Authenticated user: " + authentication.getName();
    }
}
