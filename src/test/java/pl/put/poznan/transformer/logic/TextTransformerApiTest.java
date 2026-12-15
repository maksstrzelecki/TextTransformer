package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import pl.put.poznan.transformer.rest.TextTransformerController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class TextTransformerApiTest {
    private final MockMvc api = MockMvcBuilders
            .standaloneSetup(new TextTransformerController())
            .build();

    @Test
    void defaultsToUppercase() throws Exception {
        api.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("HELLO"));
    }

    @Test
    void postAppliesUpper() throws Exception {
        String json = "{\"text\":\"Hello\",\"transforms\":[\"upper\"]}";

        api.perform(post("/transform")
                .contentType("application/json")
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("HELLO"));
    }

    @Test
    void postAppliesInverse() throws Exception {
        String json = "{\"text\":\"MirEk\",\"transforms\":[\"inverse\"]}";

        api.perform(post("/transform")
                .contentType("application/json")
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("KerIm"));
    }

    @Test
    void rejectsUnknownOperation() throws Exception {
        api.perform(get("/abc").param("transforms", "unknown"))
                .andExpect(status().isBadRequest());
    }
}
