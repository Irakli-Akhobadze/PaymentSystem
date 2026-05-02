
public class PaymentProcessor {
	
	public static void processor(Payment payment) {
		if (payment.validate()) {
			payment.processPayment();
			payment.printReceipt();
		} else {
			System.out.println("გადახდა ჩაიშალა!");
		}
	}

}
