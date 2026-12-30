package solutions.lacus.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("utils", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:utils", HelloWorld.message());
    }
}
