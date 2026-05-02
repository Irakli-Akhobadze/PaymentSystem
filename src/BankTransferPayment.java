
public class BankTransferPayment extends Payment {
	String senderName;
	String receiverName;
	String bankCode;
	public BankTransferPayment(double amount, String currency, String transactionID, String senderName, String receiverName, String bankCode) {
		super(amount, currency, transactionID);
		this.senderName = senderName;
		this.receiverName = receiverName;
		this.bankCode = bankCode;
	}
	@Override
	public boolean processPayment() {
		if (validate()) {
			System.out.println("პროცესი მუშავდება...");
			System.out.println("transfer წარმატებით დასრულდა!");
			return true;
		}
		
		System.out.println("დაფიქსირდა შეცდომა transfer-ის პროცესში!");
		return false;
	}
	@Override
	public boolean validate() {
		if ((bankCode.length() > 6 && bankCode.length() < 11) && amount > 0) {
			return true;
		}
		
		return false;
	}
	
	@Override
	public void printReceipt() {
		super.printReceipt();
		System.out.println("გამგზავნის ანგარიშის სახელი: %s".formatted(this.senderName));
		System.out.println("მიმღების ანგარიშის სახელი: %s".formatted(this.receiverName));
		System.out.println("ბანკის კოდი: %s".formatted(this.bankCode));
	}
	
	
}
