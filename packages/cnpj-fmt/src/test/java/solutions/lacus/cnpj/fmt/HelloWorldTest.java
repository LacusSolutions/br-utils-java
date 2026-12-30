package solutions.lacus.cnpj.fmt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cnpj-fmt", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cnpj-fmt", HelloWorld.message());
    }
}
