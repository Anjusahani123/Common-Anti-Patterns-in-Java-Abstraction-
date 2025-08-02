package CommonAntiPatternsInJavaAbstraction;

	// Abstract base class only if behavior varies
	abstract class PaymentGateway {
	    abstract void pay(double amount);
	}

	class PayPalGateway extends PaymentGateway {
	    public void pay(double amount) {
	        System.out.println("Paid ₹" + amount + " via PayPal.");
	    }
	}

	class StripeGateway extends PaymentGateway {
	    public void pay(double amount) {
	        System.out.println("Paid ₹" + amount + " via Stripe.");
	    }
	}

	// Service uses abstraction
	class PaymentService {
	    private final PaymentGateway gateway;

	    public PaymentService(PaymentGateway gateway) {
	        this.gateway = gateway;
	    }

	    public void process(double amount) {
	        gateway.pay(amount);
	    }
	}
