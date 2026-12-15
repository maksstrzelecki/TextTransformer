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
import pl.put.poznan.transformer.logic.TextTransformer;

import java.util.Map;

@RestController
@RequestMapping(value = "/transform", produces = MediaType.APPLICATION_JSON_VALUE)
public class TextTransformerController {
    private final TextTransformer transformer;

    public TextTransformerController(TextTransformer transformer) {
        this.transformer = transformer;
    }

    @GetMapping
    public Map<String, String> get(@RequestParam("text") String text,
            @RequestParam(value = "transforms", defaultValue = "upper") String[] transforms) {
        return applyTransforms(text, transforms);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> post(@RequestBody TransformRequest request) {
        return applyTransforms(request.text, request.transforms);
    }

    private Map<String, String> applyTransforms(String text, String[] transforms) {
        if (text == null || transforms == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "text and transforms are required");
        }
        try {
            return Map.of("text", transformer.transform(text, transforms));
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        }
    }

    public static class TransformRequest {
        public String text;
        public String[] transforms;
    }
}
