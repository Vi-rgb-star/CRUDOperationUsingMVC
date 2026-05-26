package com.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crud.entity.Movie;
import com.crud.service.MovieService;

@Controller
public class MovieController {

    @Autowired
    private MovieService service;

    // open insert page
    @GetMapping("/add")
    public String getPage() {
        return "insert.jsp";
    }

    // save movie
    @PostMapping("/save")
    public String getMovie(Movie m, Model model) {

        Movie movies = service.saveMovie(m);

        model.addAttribute("movies", movies);

        return "success.jsp";
    }

    // fetch all movies
    @GetMapping("/fetch")
    public String fetchMovie(Model model) {

        List<Movie> movies = service.fetchMovie();

        model.addAttribute("movies", movies);

        return "fetch.jsp";
    }
    
    // open update page
    @GetMapping("/updatepage")
    public String getUpdatePage() {

        return "update.jsp";
    }
 // update operation
    @PostMapping("/update")
    public String updateMovie(

            @RequestParam ("id") int id,
            @RequestParam ("name")String name,
            @RequestParam ("actor") String actor,
            @RequestParam ("actress") String actress,Model model) {

        Movie movie =
                service.updateMovie(id,name,actor,actress);
                                                  

        model.addAttribute("movies", movie);

        return "success.jsp";
    }
    //delete operation
    @GetMapping("/deletepage")
    public String getDeletepage() {
    	return "delete.jsp";
    	
    }
    @PostMapping("delete")
    public String deleteMovie(@RequestParam("id")int id,Model model) {
    	Movie movie=service.deleteMovie(id);
    	model.addAttribute("movies", movie);
    	return "success.jsp";
    }
}



