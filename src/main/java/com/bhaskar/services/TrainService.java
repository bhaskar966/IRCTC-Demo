package com.bhaskar.services;

import com.bhaskar.entities.Train;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrainService {

    private List<Train> trainList;

    private static final String TRAINS_PATH = "src/main/java/com/bhaskar/localDB/trains.json";
    private ObjectMapper objectMapper = new ObjectMapper();

    public TrainService() throws IOException {
        trainList = loadTrain();
    }

    public List<Train> loadTrain() throws IOException {
        File trains = new File(TRAINS_PATH);
        return objectMapper.readValue(trains, new TypeReference<List<Train>>() {
        });
    }

    public List<Train> searchTrains(String source, String destination) {
        return trainList.stream().filter(train ->
                validTrain(train, source, destination)
        ).collect(Collectors.toList());
    }

    private boolean validTrain(Train train, String source, String destination) {
        List<String> stationOrder = train.getStations();

        int sourceIndex = stationOrder.indexOf(source.toLowerCase());
        int destinationIndex = stationOrder.indexOf(destination.toLowerCase());

        return sourceIndex != -1 && destinationIndex != -1 && sourceIndex < destinationIndex;
    }

    public List<List<Integer>> fetchSeats(Train trainSelectedForBooking) {

        return trainList.stream().filter(train ->
                getSeats(train, trainSelectedForBooking)
        ).findFirst().get().getSeats();
    }

    private Boolean getSeats(Train train1, Train train2){
        return  train1 == train2;
    }

    public Boolean bookTrainSeats(Train trainSelectedForBooking, int row, int col){
        List<List<Integer>> seats = fetchSeats(trainSelectedForBooking);
        List<Integer> colsToSearch = seats.get(row);
        for (Integer localCol : colsToSearch){
            if(localCol == col) localCol = 0;
        }
        return Boolean.TRUE;
    }

    public void saveTrainListToFile() throws IOException {
        File trainsFile = new File(TRAINS_PATH);
        objectMapper.writeValue(trainsFile, trainList);
    }
}
