package solutions.lacus.cpf.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cpf-utils", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cpf-utils", HelloWorld.message());
    }
}
