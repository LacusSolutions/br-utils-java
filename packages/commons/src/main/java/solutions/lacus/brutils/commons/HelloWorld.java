package solutions.lacus.brutils.commons;

/**
 * Placeholder public API for the {@code solutions.lacus:br-utils-commons} artifact.
 *
 * <p>This class keeps the initial {@code 0.0.1} scaffold publishable while
 * the real API is designed.</p>
 */
public final class HelloWorld {
    /** Maven artifact identifier that exposes this class. */
    public static final String ARTIFACT_ID = "br-utils-commons";

    private static final String MESSAGE = "Hello from solutions.lacus:" + ARTIFACT_ID;

    private HelloWorld() {}

    /**
     * Returns a placeholder greeting identifying this artifact.
     *
     * @return the greeting message
     */
    public static String message() {
        return MESSAGE;
    }
}
