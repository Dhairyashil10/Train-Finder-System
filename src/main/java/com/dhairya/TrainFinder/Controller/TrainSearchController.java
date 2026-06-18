package com.dhairya.TrainFinder.Controller;

import com.dhairya.TrainFinder.dto.TrainScheduleResponse;
import com.dhairya.TrainFinder.entity.Trainschedule;
import com.dhairya.TrainFinder.service.TrainSearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search")
public class TrainSearchController {

    private TrainSearchService trainSearchService;

    public TrainSearchController(TrainSearchService trainSearchService){
        this.trainSearchService = trainSearchService;
    }

    @GetMapping("/by-code")
    public List<TrainScheduleResponse> search(
            @RequestParam String sourceCode,
            @RequestParam String destinationCode) {

        return trainSearchService.searchByStationCode(sourceCode, destinationCode);
    }


    @GetMapping("/by-name")
    public List<TrainScheduleResponse> findTrainByStationName (@RequestParam String SourceName,
                                                       @RequestParam String DestinationName){
        return trainSearchService.findTrainByStationName(SourceName.toUpperCase(),DestinationName.toUpperCase());
    }

}
