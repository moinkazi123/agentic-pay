package com.agenticpay.config;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class RazorpayOrderService {

    private final RazorpayClient client;

    public RazorpayOrderService(RazorpayClient client) {
        this.client = client;
    }

    public String createOrder(BigDecimal amountInRupees, String receiptId) throws RazorpayException {
        JSONObject request = new JSONObject();
        // Razorpay expects amount in the SMALLEST unit (paise), so ₹10.50 => 1050
        int amountPaise = amountInRupees.multiply(BigDecimal.valueOf(100)).intValue();
        request.put("amount", amountPaise);
        request.put("currency", "INR");
        request.put("receipt", receiptId);

        Order order = client.orders.create(request);
        return order.get("id"); // e.g., "order_9A33XWu170gUtm"
    }
}