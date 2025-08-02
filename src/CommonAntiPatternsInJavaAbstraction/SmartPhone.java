package CommonAntiPatternsInJavaAbstraction;

	public class SmartPhone implements Callable, Camera {
	    @Override
	    public void call(String number) {
	        System.out.println("Calling " + number);
	    }

	    @Override
	    public void takePhoto() {
	        System.out.println("Photo taken.");
	    }
	}

