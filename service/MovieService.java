package com.example.MovieBookingApplication.service;

import com.example.MovieBookingApplication.Dto.DtoMovie;
import com.example.MovieBookingApplication.Entity.Movie;
import com.example.MovieBookingApplication.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
   public  MovieRepository repository;

    public Movie addMovie(DtoMovie movieDTO){
        Movie movie = new Movie();
        movie.setName(movieDTO.getName());
        movie.setDescription(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setDuration(movieDTO.getDuration());
        movie.setLanguage(movieDTO.getLanguage());

        return repository.save(movie);

    }

    public List<Movie> getAllMovies(){
       return  repository.findAll();
    }

    public List<Movie> getMoviesByGenre(String genre){

        Optional<List<Movie>> ListOfBox=repository.findByGenre(genre);
        if(ListOfBox.isPresent()){
            return ListOfBox.get();
        }
        else throw new RuntimeException("NO Movies found for genre "+genre);
    }

    public List<Movie> getMoviesByLanguage(String language){

        Optional<List<Movie>> ListOfBox=repository.findByLanguage(language);
        if(ListOfBox.isPresent()){
            return ListOfBox.get();
        }
        else throw new RuntimeException("NO Movies found for language "+language);
    }

    public Movie getMovieByTitle(String title){

        Optional<Movie> movieBox=repository.findByName(title);
        if(movieBox.isPresent()){
            return movieBox.get();
        }
        else throw new RuntimeException("NO Movies found for Title "+title);
    }

    public Movie updateMovie(Long id, DtoMovie movieDTO) {

        Movie movie = repository.findById(id).orElseThrow(() -> new RuntimeException("No Movie found for the id " + id));

        movie.setName(movieDTO.getName());
        movie.setDescription(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setDuration(movieDTO.getDuration());
        movie.setLanguage(movieDTO.getLanguage());

        return repository.save(movie);

    }

    public void deleteMovie(Long id){

        repository.deleteById(id);
    }
}




