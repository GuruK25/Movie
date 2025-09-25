package com.task.moviecrud.controller;

import com.task.moviecrud.model.Movie;
import com.task.moviecrud.service.MovieService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.MethodOverride;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("/")
    public String getMain()
    {
        return "main";  //main.html
    }

    @GetMapping("/insert")
    public String addMovie()
    {
        return "addMovieForm";  //addMovieForm.html
    }

    @PostMapping("/insert")
    public String addMovie(@ModelAttribute Movie movie)
    {
        //  add logic to database
        movieService.addMovie(movie);
        return "redirect:/";  //main.html
    }

    @GetMapping("/fetch")
    public String fetchMovie(ModelMap modelMap)
    {
        List<Movie> movies = movieService.fetchMovie();

        modelMap.put("movieList", movies);
        return "movieListTable";
    }

    @GetMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id)
    {
        movieService.deleteById(id);
        return "redirect:/fetch";
    }

    @GetMapping("/getUpdate/{id}")
    public String getUpdateForm(@PathVariable Long id, ModelMap modelMap)
    {
        Movie movie = movieService.getMovieById(id);
        modelMap.put("movie", movie);

        return "getUpdateForm";
    }

    @PostMapping("/update")
    public String updateMovie(@ModelAttribute Movie movie)
    {
        movieService.updateMovie(movie);
        return "redirect:/fetch";
    }

}

