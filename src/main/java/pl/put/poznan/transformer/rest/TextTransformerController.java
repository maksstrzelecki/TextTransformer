package pl.put.poznan.transformer.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping(value = "/transform", produces = MediaType.APPLICATION_JSON_VALUE)
public class TextTransformerController {
    @GetMapping
    public Map<String, String> get(@RequestParam("text") String text,
            @RequestParam(value = "transforms", required = false) String[] transforms) {
        return Map.of("text", text);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> post(@RequestBody TransformRequest request) {
        if (request.text == null || request.transforms == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "text and transforms are required");
        }
        return Map.of("text", request.text);
    }

    public static class TransformRequest {
        public String text;
        public String[] transforms;
    }
}
