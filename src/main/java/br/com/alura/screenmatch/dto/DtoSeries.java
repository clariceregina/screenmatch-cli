package br.com.alura.screenmatch.dto;

import br.com.alura.screenmatch.model.Category;

public record DtoSeries (
        Long id,
        String title,
        Integer totalSeasons,
        Double rating,
        Category genre,
        String actors,
        String poster,
        String plot
) {
}
