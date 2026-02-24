package com.example.MovieBookingApplication.service;


import com.example.MovieBookingApplication.Dto.TheaterDto;
import com.example.MovieBookingApplication.Entity.Theater;
import com.example.MovieBookingApplication.Repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TheaterService {

    @Autowired
    private TheaterRepository theaterrepository;

    public Theater addTheater(TheaterDto theaterDTO){

        Theater theater = new Theater();

        theater.setTheaterName(theaterDTO.getTheaterName());
        theater.setTheaterLocation(theaterDTO.getTheaterLocation());
        theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
        theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());

        return theaterrepository.save(theater);
    }

    public List<Theater> getTheaterByLocation(String Location) {

        Optional<List<Theater>> listOfTheaterBox = theaterrepository.findByTheaterLocation(Location);

        if (listOfTheaterBox.isPresent()) {
            return listOfTheaterBox.get();
        }
        else {
            throw new RuntimeException("No theater found for the location entered"+Location);
    }
    }
    public Theater updateTheater(Long id,TheaterDto theaterDTO){

        Theater theater=theaterrepository.findById(id).orElseThrow(()-> new RuntimeException(" No theater found for the id"+id));

        theater.setTheaterName(theaterDTO.getTheaterName());
        theater.setTheaterLocation(theaterDTO.getTheaterLocation());
        theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
        theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());

        return theaterrepository.save(theater);
    }
    public void deleteTheater(Long id){
        theaterrepository.deleteById(id);

    }
}
