
package com.agenticpay.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final RazorpayOrderService orderService;

    public PaymentController(RazorpayOrderService orderService) {
        this.orderService = orderService;
    }

    // Example request:
    // POST /payments/order  JSON: {"amount":"499.00","receipt":"rcpt-1001"}
    @PostMapping("/order")
    public ResponseEntity<?> createOrder(@RequestBody Map<String, String> body) {
        try {
            BigDecimal amount = new BigDecimal(body.get("amount"));
            String receipt = body.getOrDefault("receipt", "rcpt-" + System.currentTimeMillis());
            String orderId = orderService.createOrder(amount, receipt);
            return ResponseEntity.ok(Map.of("orderId", orderId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}