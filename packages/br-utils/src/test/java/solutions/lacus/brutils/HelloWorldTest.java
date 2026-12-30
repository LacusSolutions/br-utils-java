package solutions.lacus.brutils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("br-utils", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:br-utils", HelloWorld.message());
    }
}
