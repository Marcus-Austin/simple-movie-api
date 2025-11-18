package com.challenge.uber.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.challenge.uber.model.MovieLocation;
import com.challenge.uber.service.MovieLocationService;

@RestController
@RequestMapping("/movies")
public class MovieLocationController {

    private final MovieLocationService service;

    public MovieLocationController(MovieLocationService service){
        this.service = service;
    }

    @GetMapping
    public List<MovieLocation> getAll(@RequestParam Optional<String> title){
        return title.map(service::filterByTitle)
        .orElseGet(service::getAllMovies);
    }

}
