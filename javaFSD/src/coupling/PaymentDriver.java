package coupling;
class DebitCard implements Payment{
	@Override
	public
	void pay() {
		System.out.println("Paid using Debit card");
	}
	
}

class Billing{
	Payment payment;
	Billing(Payment payment)
	{
		this.payment=payment;
	}
	void paymentType()
	{
		payment.pay();
	}
}
public class PaymentDriver {
	public static void main(String[] args) {
		Billing b=new Billing(new DebitCard());
		b.paymentType();
		Billing b1=new Billing(new CreditCard());
		b1.paymentType();
		Billing b2=new Billing(new Cash());
		b2.paymentType();
	}
}

class CreditCard implements Payment{
	@Override
	public
	void pay() {
		System.out.println("Paid using Credit Card");
	}
}
class Cash implements Payment{
	@Override
	public
	void pay() {
		System.out.println("Paid using Cash");
	}
}
