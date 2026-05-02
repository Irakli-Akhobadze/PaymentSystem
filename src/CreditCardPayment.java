
public class CreditCardPayment extends Payment {
	
	String cardNumber;
	
	public CreditCardPayment(double amount, String currency, String transactionID, String cardNumber) {
		super(amount, currency, transactionID);
		this.cardNumber = cardNumber;
	}


	@Override
	public boolean processPayment() {
		if (validate()) {
			System.out.println("საბანკო ბარათით გადახდა მუშავდება...");
			System.out.println("საბანკო ბარათით გადახდა წარმატებით დასრულდა!");
			return true;
		}
		
		System.out.println("საბანკო ბარათით გადახდისას დაფიქსირდა შეცდომა!");
		return false;
	}

	@Override
	public boolean validate() {
		if (amount > 0 && cardNumber.length() >= 13 && cardNumber.length() <= 19) {
			return true;
		}
		
		return false;
	}
	
	@Override
	public void printReceipt() {
	    super.printReceipt();
	    System.out.println("საბანკო ბარათის ნომერი: %s".formatted(this.cardNumber));
	}
	
	 
}
