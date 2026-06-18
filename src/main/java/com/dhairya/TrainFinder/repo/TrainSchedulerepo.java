package com.dhairya.TrainFinder.repo;

import com.dhairya.TrainFinder.entity.Trainschedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainSchedulerepo extends JpaRepository<Trainschedule,Long> {


    List<Trainschedule> findBySource_StationCodeAndDestination_StationCode(String sourceCode, String destinationCode);

    List<Trainschedule> findBySource_StationNameAndDestination_StationName(String sourceName, String destinationName);

}
