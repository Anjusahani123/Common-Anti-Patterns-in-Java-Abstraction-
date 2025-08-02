package CommonAntiPatternsInJavaAbstraction;

	public class Car {
	    private final Engine engine = new Engine();

	    public void drive() {
	        engine.start();
	        System.out.println("Car is driving...");
	    }
	}
