package com.dhairya.TrainFinder.dto;

import java.time.LocalTime;

public class TrainScheduleResponse {

    private String trainName;
    private String trainNumber;
    private String sourceCode;
    private String destinationCode;
    private LocalTime departureTime;
    private LocalTime arrivalTime;

    public TrainScheduleResponse(String trainName,
                                 String trainNumber,
                                 String sourceCode,
                                 String destinationCode,
                                 LocalTime departureTime,
                                 LocalTime arrivalTime) {

        this.trainName = trainName;
        this.trainNumber = trainNumber;
        this.sourceCode = sourceCode;
        this.destinationCode = destinationCode;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    // getters only (no setters needed)
    public String getTrainName() { return trainName; }
    public String getTrainNumber() { return trainNumber; }
    public String getSourceCode() { return sourceCode; }
    public String getDestinationCode() { return destinationCode; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
}
