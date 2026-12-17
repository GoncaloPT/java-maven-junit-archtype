package ${package};

/**
 * Application entry point.
 */
public class App {

    /**
     * Returns a greeting.
     *
     * @return greeting message
     */
    public static String greeting() {
        return "Hello World!";
    }

    /**
     * Prints a greeting.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println(greeting());
    }
}
