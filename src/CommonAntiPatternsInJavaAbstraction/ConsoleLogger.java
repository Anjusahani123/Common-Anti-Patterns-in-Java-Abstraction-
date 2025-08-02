package CommonAntiPatternsInJavaAbstraction;
interface Logger {
	    void log(String message);

	    default void logInfo(String message) {
	        log("[INFO]: " + message);
	    }

	    default void logError(String message) {
	        log("[ERROR]: " + message);
	    }
	}

	class ConsoleLogger implements Logger {
	    public void log(String message) {
	        System.out.println(message);
	    }
}
