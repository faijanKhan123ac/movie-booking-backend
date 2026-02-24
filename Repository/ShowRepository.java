package com.example.MovieBookingApplication.Repository;

import com.example.MovieBookingApplication.Entity.Movie;
import com.example.MovieBookingApplication.Entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long> {
    Optional<List<Show>>  findByMovieId(Long movieid);
    Optional<List<Show>>  findByTheaterId(Long theaterid);

}
