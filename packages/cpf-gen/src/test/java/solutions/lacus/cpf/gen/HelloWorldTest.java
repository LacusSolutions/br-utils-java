package solutions.lacus.cpf.gen;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cpf-gen", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cpf-gen", HelloWorld.message());
    }
}
