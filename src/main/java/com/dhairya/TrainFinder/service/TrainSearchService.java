package com.dhairya.TrainFinder.service;


import com.dhairya.TrainFinder.dto.TrainScheduleResponse;
import com.dhairya.TrainFinder.entity.Trainschedule;
import com.dhairya.TrainFinder.repo.TrainSchedulerepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainSearchService {

    private TrainSchedulerepo trainSchedulerepo;

    public TrainSearchService(TrainSchedulerepo trainSchedulerepo){
        this.trainSchedulerepo = trainSchedulerepo;
    }

    public List<TrainScheduleResponse> searchByStationCode(String sourceCode, String destinationCode) {

        List<Trainschedule> schedules =
                trainSchedulerepo.findBySource_StationCodeAndDestination_StationCode(
                        sourceCode, destinationCode);

        return schedules.stream()
                .map(schedule -> new TrainScheduleResponse(
                        schedule.getTrain().getTrainName(),
                        schedule.getTrain().getTrainNumber(),
                        schedule.getSource().getStationCode(),
                        schedule.getDestination().getStationCode(),
                        schedule.getDepartureTime(),
                        schedule.getArrivalTime()
                ))
                .toList();
    }


    public List<TrainScheduleResponse> findTrainByStationName(String sourceName, String destinationName) {

        List<Trainschedule> schedules =
                trainSchedulerepo
                        .findBySource_StationNameAndDestination_StationName(
                                sourceName, destinationName);

        return schedules.stream()
                .map(schedule -> new TrainScheduleResponse(
                        schedule.getTrain().getTrainName(),
                        schedule.getTrain().getTrainNumber(),
                        schedule.getSource().getStationName(),
                        schedule.getDestination().getStationName(),
                        schedule.getDepartureTime(),
                        schedule.getArrivalTime()
                ))
                .toList();
    }

}
