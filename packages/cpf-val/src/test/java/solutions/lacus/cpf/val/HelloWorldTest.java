package solutions.lacus.cpf.val;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {
    @Test
    void returnsArtifactGreeting() {
        assertEquals("cpf-val", HelloWorld.ARTIFACT_ID);
        assertEquals("Hello from solutions.lacus:cpf-val", HelloWorld.message());
    }
}
