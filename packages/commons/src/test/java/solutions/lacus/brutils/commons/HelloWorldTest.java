package solutions.lacus.brutils.commons;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("br-utils-commons", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:br-utils-commons", HelloWorld.message());
    }
}
