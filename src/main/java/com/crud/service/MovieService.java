package com.crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.dao.MovieDao;
import com.crud.entity.Movie;

@Service
public class MovieService {
   
	@Autowired
	private MovieDao dao;
	//insert operation
	public Movie saveMovie(Movie m) {
		return dao.insertMovie(m);
	}
	
	//fetch operation
	public List<Movie> fetchMovie() {
		return dao.fetchAllMovies();
	}
	
	//update operation
	 public Movie updateMovie(int id,
             String name,
             String actor,String actress){
              

return dao.updateMovie(id, name,actor,actress);
}
	 //delete operation
	 public Movie deleteMovie(int id) {
		 return dao.deleteMovie(id);
	 }
}
