package com.task.moviecrud.service;

import com.task.moviecrud.model.Movie;
import com.task.moviecrud.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MovieService {

    @Autowired
    MovieRepository movieRepository;

    public void addMovie(Movie movie)
    {
        movieRepository.save(movie);
    }

    public List<Movie> fetchMovie()
    {
        return movieRepository.findAll();
    }

    public void deleteById(Long id)
    {
        movieRepository.deleteById(id);
    }

    public Movie getMovieById(Long id)
    {
        Optional<Movie> movie = movieRepository.findById(id);
        return movie.get();
    }

    public void updateMovie(Movie movie)
    {
        movieRepository.save(movie);
    }

}
