package pl.put.poznan.transformer.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import pl.put.poznan.transformer.logic.TextTransformer;

import java.util.Map;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class TextTransformerController {

    private static final String DEFAULT_TRANSFORMS = "upper,escape";

    @GetMapping("/transform")
    public Map<String, String> getByQuery(@RequestParam("text") String text,
            @RequestParam(value = "transforms", defaultValue = DEFAULT_TRANSFORMS) String[] transforms) {
        return applyTransforms(text, transforms);
    }

    @GetMapping("/{text:.+}")
    public Map<String, String> get(@PathVariable String text,
            @RequestParam(value = "transforms", defaultValue = DEFAULT_TRANSFORMS) String[] transforms) {
        return applyTransforms(text, transforms);
    }

    @PostMapping(value = "/transform", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> transform(@RequestBody TransformRequest request) {
        return applyTransforms(request.text, request.transforms);
    }

    @PostMapping(value = "/{text}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> post(@PathVariable String text, @RequestBody String[] transforms) {
        return applyTransforms(text, transforms);
    }

    private Map<String, String> applyTransforms(String text, String[] transforms) {
        if (text == null || transforms == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "text and transforms are required");
        }
        for (String name : transforms) {
            if (name == null || name.isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Transformation name is required");
            }
        }
        try {
            return Map.of("text", new TextTransformer(transforms).transform(text));
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage(), exception);
        }
    }

    public static class TransformRequest {
        public String text;
        public String[] transforms;
    }
}
