package com.crud.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.stereotype.Repository;

import com.crud.entity.Movie;

@Repository
public class MovieDao {
   //insert operation
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("qsp");
	
	Scanner sc=new Scanner(System.in);
	public Movie insertMovie(Movie m) {
		EntityManager em=emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(m);
		em.getTransaction().commit();
		return m;
	}
	
	//fetch all movies
	public List<Movie> fetchAllMovies(){
		EntityManager em=emf.createEntityManager();
		List<Movie>movies=em.createQuery("select m from Movie m",Movie.class).getResultList();
		return movies;
	}
	//update movie operation
	 public Movie updateMovie(int id,String  name, String  actor,String actress) {

EntityManager em = emf.createEntityManager();

em.getTransaction().begin();

Movie movie = em.find(Movie.class, id);
if(movie != null) {

    movie.setName(name);
    movie.setActor(actor);
    movie.setActress(actress);

em.getTransaction().commit();

}
return movie;	 	
}
	 //delete operation
	 public Movie deleteMovie(int id) {
		 EntityManager em=emf.createEntityManager();
		 em.getTransaction().begin();
		 
	 Movie movie=em.find(Movie.class, id);
	 if(movie !=null) {
		 em.remove(movie);
		 }
	 em.getTransaction().commit();
	 return movie;
	 }
}

