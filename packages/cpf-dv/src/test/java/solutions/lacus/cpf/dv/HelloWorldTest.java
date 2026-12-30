package solutions.lacus.cpf.dv;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cpf-dv", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cpf-dv", HelloWorld.message());
    }
}
