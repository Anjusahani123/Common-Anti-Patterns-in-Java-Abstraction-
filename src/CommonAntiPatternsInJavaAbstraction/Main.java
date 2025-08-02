package CommonAntiPatternsInJavaAbstraction;

	public class Main {
	    public static void main(String[] args) {
	        // Interface Segregation
	        SmartPhone phone = new SmartPhone();
	        phone.call("9876543210");
	        phone.takePhoto();

	        // Composition
	        Car car = new Car();
	        car.drive();

	        // Abstraction with payment
	        PaymentService service = new PaymentService(new StripeGateway());
	        service.process(500.00);

	        // Logger
	        Logger logger = new ConsoleLogger();
	        logger.logInfo("Application started successfully.");
	    }
	}

