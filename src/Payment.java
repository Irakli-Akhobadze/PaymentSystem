
public abstract class Payment {
	double amount;
	String currency;
	String transactionID;
	
	public Payment(double amount, String currency, String transactionID) {
		this.amount = amount;
		this.currency = currency;
		this.transactionID = transactionID;
	}
	
	public abstract boolean processPayment();
	
	public boolean validate() {
		if (amount > 0) {
			return true;
		}
		
		return false;
	}
	
	public void printReceipt() {
		System.out.println("გადახდილი თანხაა: %s".formatted(this.amount));
		System.out.println("ვალუტა: %s".formatted(this.currency));
		System.out.println("ტრანზაქციის ნომერი: %s".formatted(this.transactionID));
	}
}
