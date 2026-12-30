package solutions.lacus.cnpj.dv;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cnpj-dv", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cnpj-dv", HelloWorld.message());
    }
}
