package br.com.alura.screenmatch.controller;

import br.com.alura.screenmatch.dto.DtoSeries;
import br.com.alura.screenmatch.service.SeriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SeriesController {

    @Autowired
    SeriesService service;

    @GetMapping("/series")
    public List<DtoSeries> getSeries() {
        return service.getAllSeries();
    }
}
