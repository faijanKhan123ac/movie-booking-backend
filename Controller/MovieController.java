package com.example.MovieBookingApplication.Controller;

import com.example.MovieBookingApplication.Dto.DtoMovie;
import com.example.MovieBookingApplication.Entity.Movie;
import com.example.MovieBookingApplication.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @Autowired
    public MovieService service;

    @PostMapping("/addmovie")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Movie> addMovie(@RequestBody DtoMovie movieDTO){
        return ResponseEntity.ok(service.addMovie(movieDTO));
    }

    @GetMapping("/getallmovies")
    public ResponseEntity<List<Movie>>getAllMovies(){
        return ResponseEntity.ok(service.getAllMovies());
    }


    @GetMapping("/getmoviesbygenre")
    public ResponseEntity<List<Movie>>getMoviesByGenre(@RequestParam String genre){
        return ResponseEntity.ok(service.getMoviesByGenre(genre));
    }


    @GetMapping("/getmoviesbylanguage")
    public ResponseEntity<List<Movie>> getMoviesByLanguage(@RequestParam String language){
        return ResponseEntity.ok(service.getMoviesByLanguage(language));
    }


    @GetMapping("/getmoviebytitle")
    public ResponseEntity<Movie> getMovieByTitle(@RequestParam String title){

        return ResponseEntity.ok(service.getMovieByTitle(title));
    }


    @PutMapping("/updatemovie/{id}")
    @PreAuthorize("haseRole('ADMIN')")

    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @RequestBody DtoMovie movieDTO){
        return ResponseEntity.ok(service.updateMovie(id,movieDTO));
    }


    @DeleteMapping("/deleteMovie/{id}")
    @PreAuthorize("haseRole('ADMIN')")

    public ResponseEntity<Void> deleteMovie(@PathVariable Long id){
       service.deleteMovie(id);
       return ResponseEntity.ok().build();
    }
}
