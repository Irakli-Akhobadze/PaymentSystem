
public class PayPalPayment extends Payment {
	String senderEmail;
	String receiverEmail;
	public PayPalPayment(double amount, String currency, String transactionID, String senderEmail, String receiverEmail) {
		super(amount, currency, transactionID);
		this.senderEmail = senderEmail;
		this.receiverEmail = receiverEmail;
	}
	@Override
	public boolean processPayment() {
		if (validate()) {
			System.out.println("პროცესი მუშავდება...");
			System.out.println("PayPal-ით გადახდა წარმატებით დასრულდა!");
			return true;
		}
		
		System.out.println("დაფიქსირდა შეცდომა PayPal-ით გადარიცხვისას!");
		return false;
	}
	@Override
	public boolean validate() {
		if ((senderEmail.contains("@") && receiverEmail.contains("@")) && amount > 0) {
			return true;
		}
		
		return false;
	}
	
	@Override
	public void printReceipt() {
		super.printReceipt();
		System.out.println("გამგზავნის ელ.ფოსტა: %s".formatted(this.senderEmail));
		System.out.println("მიმღების ელ.ფოსტა: %s".formatted(this.receiverEmail));
	}
}
