package pl.put.poznan.transformer.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import pl.put.poznan.transformer.logic.TextTransformer;

import java.util.Map;

@RestController
public class TextTransformerController {

    @PostMapping(value = "/transform", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> transform(@RequestBody TransformRequest request) {
        if (request.text == null || request.transforms == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "text and transforms are required");
        }
        return Map.of("text", applyTransforms(request.text, request.transforms));
    }

    @GetMapping(value = "/{text}", produces = MediaType.APPLICATION_JSON_VALUE)
    public String get(@PathVariable String text,
                      @RequestParam(value = "transforms", defaultValue = "upper") String[] transforms) {
        return applyTransforms(text, transforms);
    }

    @PostMapping(value = "/{text}", produces = MediaType.APPLICATION_JSON_VALUE)
    public String post(@PathVariable String text, @RequestBody String[] transforms) {
        return applyTransforms(text, transforms);
    }

    private String applyTransforms(String text, String[] transforms) {
        try {
            return new TextTransformer(transforms).transform(text);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        }
    }

    public static class TransformRequest {
        public String text;
        public String[] transforms;
    }
}
