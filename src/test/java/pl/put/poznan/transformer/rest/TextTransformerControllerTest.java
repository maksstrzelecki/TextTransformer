package pl.put.poznan.transformer.rest;

import java.net.URI;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import pl.put.poznan.transformer.app.TextTransformerApplication;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = TextTransformerApplication.class)
@AutoConfigureMockMvc
class TextTransformerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void legacyGetPreservesTerminalPeriodAndExpandsAbbreviation() throws Exception {
        mockMvc.perform(get(URI.create("/Pan%20prof.")).param("transforms", "expand"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text", is("Pan profesor.")));
    }

    @Test
    void defaultTransformsUppercaseAndEscapeHtml() throws Exception {
        mockMvc.perform(get("/transform").param("text", "Hello <world>"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text", is("HELLO &lt;WORLD&gt;")));
    }

    @Test
    void unknownTransformationReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/transform")
                        .param("text", "hello")
                        .param("transforms", "not-a-transform"))
                .andExpect(status().isBadRequest());
    }
}
