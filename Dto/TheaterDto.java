package com.example.MovieBookingApplication.Dto;

import lombok.Data;

@Data
public class TheaterDto {

    private String theaterName;
    private String theaterLocation;
    private Integer theaterCapacity;
    private String theaterScreenType;

    public TheaterDto(String theaterName, String theaterLocation, Integer theaterCapacity, String theaterScreenType) {
        this.theaterName = theaterName;
        this.theaterLocation = theaterLocation;
        this.theaterCapacity = theaterCapacity;
        this.theaterScreenType = theaterScreenType;
    }
    public TheaterDto(){

    }
    public String getTheaterName() {
        return theaterName;
    }



    public void setTheaterName(String theaterName) {
        this.theaterName = theaterName;
    }

    public String getTheaterLocation() {
        return theaterLocation;
    }

    public void setTheaterLocation(String theaterLocation) {
        this.theaterLocation = theaterLocation;
    }

    public Integer getTheaterCapacity() {
        return theaterCapacity;
    }

    public void setTheaterCapacity(Integer theaterCapacity) {
        this.theaterCapacity = theaterCapacity;
    }

    public String getTheaterScreenType() {
        return theaterScreenType;
    }

    public void setTheaterScreenType(String theaterScreenType) {
        this.theaterScreenType = theaterScreenType;
    }
}
