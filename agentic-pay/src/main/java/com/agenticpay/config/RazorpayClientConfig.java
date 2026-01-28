package com.agenticpay.config;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayClientConfig {

    @Bean
    public RazorpayClient razorpayClient(
            @Value("${rzp.key}") String key,
            @Value("${rzp.secret}") String secret
    ) throws RazorpayException {
        // This client automatically talks to Razorpay's API gateway.
        // In Test Mode, using test keys is enough to keep you in sandbox. [2](https://razorpay.com/docs/api/)
        return new RazorpayClient(key, secret);
    }
}
