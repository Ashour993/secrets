package com.secrets.secrets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Value("${nonsecret.key}")
    String nonsecretKey;

     @Value("${secret.key}")
    String secretKey;

    @GetMapping
    public String getSecret() {
        return "This is a non-secret key: " + nonsecretKey + " and this is a secret key: " + secretKey;
    
}
}

