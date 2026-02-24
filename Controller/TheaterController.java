package com.example.MovieBookingApplication.Controller;

import com.example.MovieBookingApplication.Dto.TheaterDto;
import com.example.MovieBookingApplication.Entity.Theater;
import com.example.MovieBookingApplication.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theater")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    @PostMapping("/addtheater")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Theater> addTheater(@RequestBody TheaterDto theaterDto){

        return ResponseEntity.ok(theaterService.addTheater(theaterDto));
    }

    @GetMapping("/gettheaterbylocation")
    public ResponseEntity<List<Theater>> getTheaterByLocation(@RequestParam String Location ){
        System.out.println("hi");
        return ResponseEntity.ok(theaterService.getTheaterByLocation(Location));
    }

    @PutMapping("/updatetheater/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Theater> updateTheater(@PathVariable Long id, @RequestBody TheaterDto theaterDto){

        return ResponseEntity.ok(theaterService.updateTheater(id,theaterDto));
    }

    @DeleteMapping("/deletetheater/{id}")
    public ResponseEntity<Void> deleteTheater(@PathVariable Long id) {
        theaterService.deleteTheater(id);
        return ResponseEntity.ok().build();
    }

}
