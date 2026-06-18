package com.dhairya.TrainFinder.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Station {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stationName;

    private String stationCode;

    @OneToMany(mappedBy = "source", cascade = CascadeType.ALL)
    private List<Trainschedule> sourceSchedules;

    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL)
    private List<Trainschedule> destinationSchedules;

    public List<Trainschedule> getSourceSchedules() {
        return sourceSchedules;
    }

    public void setSourceSchedules(List<Trainschedule> sourceSchedules) {
        this.sourceSchedules = sourceSchedules;
    }

    public List<Trainschedule> getDestinationSchedules() {
        return destinationSchedules;
    }

    public void setDestinationSchedules(List<Trainschedule> destinationSchedules) {
        this.destinationSchedules = destinationSchedules;
    }

    public Station()
    {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public String getStationCode() {
        return stationCode;
    }

    public void setStationCode(String stationCode) {
        this.stationCode = stationCode;
    }
}
