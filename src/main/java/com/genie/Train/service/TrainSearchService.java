package com.genie.Train.service;

import com.genie.Train.entity.TrainSchedule;
import com.genie.Train.repo.TrainScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainSearchService {

    private final TrainScheduleRepository trainScheduleRepository;

    // ✅ Constructor Injection (preferred over @Autowired field injection)
    public TrainSearchService(TrainScheduleRepository trainScheduleRepository) {
        this.trainScheduleRepository = trainScheduleRepository;
    }

    // ✅ Search by station codes
    public List<TrainSchedule> findTrainByStationCode(String sourceCode, String destinationCode) {
        return trainScheduleRepository
                .findBySource_StationCodeAndDestination_StationCode(sourceCode, destinationCode);
    }

    // ✅ Search by station names
    public List<TrainSchedule> findTrainByStationName(String sourceName, String destinationName) {
        return trainScheduleRepository
                .findBySource_StationNameAndDestination_StationName(sourceName, destinationName);
    }
}
