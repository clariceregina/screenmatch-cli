package br.com.alura.screenmatch.service;

import br.com.alura.screenmatch.dto.DtoSeries;
import br.com.alura.screenmatch.repository.SeriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SeriesService {
    @Autowired
    private SeriesRepository repository;

    public List<DtoSeries> getAllSeries() {
        return repository
            .findAll()
            .stream()
            .map(s -> new DtoSeries(s.getId(), s.getTitle(), s.getTotalSeasons(), s.getRating(), s.getGenre(), s.getActors(), s.getPoster(), s.getPlot()))
            .collect(Collectors.toList());
    }
}
