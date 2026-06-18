package com.dhairya.TrainFinder.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Train {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trainName;

    private String trainNumber;

    @OneToMany(mappedBy = "train" , cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Trainschedule> trainscheduleList;


    public Train()
    {

    }

    public List<Trainschedule> getTrainscheduleList() {
        return trainscheduleList;
    }

    public void setTrainscheduleList(List<Trainschedule> trainscheduleList) {
        this.trainscheduleList = trainscheduleList;
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }
}
