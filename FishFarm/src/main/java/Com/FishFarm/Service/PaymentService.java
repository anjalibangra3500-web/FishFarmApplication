package Com.FishFarm.Service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public String processPayment(String paymentType) {

        if(paymentType.equals("UPI")) {
            return "UPI Payment Success";
        }

        return "Payment Success";
    }
}
