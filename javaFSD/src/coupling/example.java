package coupling;

	
	class EmailService implements Notification {
	    public void send() {
	        System.out.println("Sending Email");
	    }
	}

	class SMSService implements Notification {
	    public void send() {
	        System.out.println("Sending SMS");
	    }
	}

	class Order {
	    Notification ser;

	    Order(Notification ser) {
	        this.ser = ser;
	    }

	    void placeOrder() {
	        ser.send();
	    }
	}

	public class example {
	    public static void main(String[] args) {
	        Notification n1 = new EmailService();
	        Order o1 = new Order(n1);
	        o1.placeOrder();

	        Notification n2 = new SMSService();
	        Order o2 = new Order(n2);
	        o2.placeOrder();
	    }
	}

