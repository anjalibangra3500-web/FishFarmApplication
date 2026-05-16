package Com.FishFarm.Service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public String processPayment(String paymentType) {

        if(paymentType.equals("UPI")) {
            return "UPI Payment Success";
        }
       // System.out.println("Local Code");
        return "Payment Success";
    }
}
