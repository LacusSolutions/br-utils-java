package solutions.lacus.cnpj.val;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cnpj-val", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cnpj-val", HelloWorld.message());
    }
}
