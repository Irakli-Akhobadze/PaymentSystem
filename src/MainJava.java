
public class MainJava {
	public static void main(String[] args) {
		Payment[] payments = { new CreditCardPayment(200.5, "USD", "TXN9F3A7B2C1D", "4175 1234 5678 9012"),
				new PayPalPayment(1225.73, "GEL", "TXN6Y2U7I4O8P", "irakliakhoba@gmail.com", "nikaKapanadze_07@gmail.com"),
				new BankTransferPayment(333, "GBP", "TXN8A4L6R2T9X", "Irakli_A7", "NikolozK77", "BAGAGE22")
				
		};
		
		for (int i = 0; i < payments.length; i++) {
			PaymentProcessor.processor(payments[i]);
		}
	}
}
