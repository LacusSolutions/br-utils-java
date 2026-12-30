package solutions.lacus.cnpj.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cnpj-utils", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cnpj-utils", HelloWorld.message());
    }
}
