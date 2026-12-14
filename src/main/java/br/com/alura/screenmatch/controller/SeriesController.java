package br.com.alura.screenmatch.controller;

import br.com.alura.screenmatch.dto.DtoSeries;
import br.com.alura.screenmatch.model.Episodes;
import br.com.alura.screenmatch.model.Series;
import br.com.alura.screenmatch.repository.SeriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class SeriesController {

    @Autowired
    private SeriesRepository repository;

    @GetMapping("/series")
    public List<DtoSeries> getSeries() {
        return repository
                .findAll()
                .stream()
                .map(s -> new DtoSeries(s.getId(), s.getTitle(), s.getTotalSeasons(), s.getRating(), s.getGenre(), s.getActors(), s.getPoster(), s.getPlot()))
                .collect(Collectors.toList())
                ;
    }
}
