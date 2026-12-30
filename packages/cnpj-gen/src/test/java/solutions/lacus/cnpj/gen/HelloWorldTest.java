package solutions.lacus.cnpj.gen;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cnpj-gen", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cnpj-gen", HelloWorld.message());
    }
}
