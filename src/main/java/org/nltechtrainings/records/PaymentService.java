package org.nltechtrainings.records;

import java.util.logging.Level;
import java.util.logging.Logger;

public class PaymentService {

    private static final Logger logger =
            Logger.getLogger(PaymentService.class.getName());

    public void processPayment(int amount) {

        logger.info("Starting payment processing. Amount: " + amount);

        try {
            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Payment amount must be greater than zero");
            }

            logger.info("Payment processed successfully.");

        } catch (IllegalArgumentException e) {
            logger.log(Level.SEVERE, "Payment processing failed.", e);
        }
    }

    public static void main(String[] args) {
        PaymentService service = new PaymentService();

        service.processPayment(1000);
        service.processPayment(-100);
    }
}
