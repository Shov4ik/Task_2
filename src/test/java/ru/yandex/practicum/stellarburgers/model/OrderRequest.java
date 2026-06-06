package ru.yandex.practicum.stellarburgers.model;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
public class OrderRequest {

    private final List<String> ingredients;

    public Map<String, List<String>> toRequestBody() {
        return Map.of("ingredients", ingredients);
    }
}
