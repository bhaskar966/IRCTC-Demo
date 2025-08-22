package com.bhaskar.services;

import com.bhaskar.entities.Train;
import com.bhaskar.entities.User;
import com.bhaskar.util.UserServiceUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserBookingService {

    private User currentUser;

    private List<User> userList;
    private ObjectMapper objectMapper = new ObjectMapper();
    private static final String USERS_PATH = "src/main/java/com/bhaskar/localDB/users.json";
    public UserBookingService(User user) throws IOException {
        this.currentUser = user;
        loadUsers();
    }

    public UserBookingService() throws IOException {
        userList = loadUsers();
    }
    public List<User> loadUsers() {
        try {
            File users = new File(USERS_PATH);
            return objectMapper.readValue(users, new TypeReference<List<User>>() {});
        }catch (IOException ex){
            System.out.println(ex);
            return new ArrayList<>();
        }

    }

    public Boolean loginUser(){
        Optional<User> foundUser = userList.stream().filter( user1 -> {
            return user1.getName().equalsIgnoreCase(currentUser.getName()) && UserServiceUtil.checkPassword(user1.getPassword(), user1.getHashed_password());
        }).findFirst();
        return foundUser.isPresent();
    }

    public Boolean signUp(User user){
        try {
            userList.add(user);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch (IOException e){
            return Boolean.FALSE;
        }
    }

    public void saveUserListToFile() throws IOException {
        File usersFile = new File(USERS_PATH);
        objectMapper.writeValue(usersFile, userList);
    }

    public void fetchBooking(){
        currentUser.printTicketList();
    }

    public Boolean cancelBooking(String ticketId){
        if(currentUser.get_tickets_booked().isEmpty()) return Boolean.FALSE;
        else {
            currentUser.set_tickets_booked(new ArrayList<>());
            return Boolean.TRUE;
        }
    }

    public List<Train> getTrains(String source, String destination){
        try {
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source = source, destination = destination);
        }catch (IOException ex){
            return new ArrayList<>();
        }
    }

    public List<List<Integer>> fetchSeats(Train trainSelectedForBooking) {
        try {
            TrainService trainService = new TrainService();
            return trainService.fetchSeats(trainSelectedForBooking);
        }catch (IOException ex){
            System.out.println(ex.fillInStackTrace().toString());
            return new ArrayList<>();
        }
    }

    public Boolean bookTrainSeat(Train trainSelectedForBooking, int row, int col) {
        try {
            TrainService trainService = new TrainService();
            return trainService.bookTrainSeats(trainSelectedForBooking, row, col);
        } catch (IOException e) {
            System.out.println(e.toString());
            return Boolean.FALSE;
        }
    }
}
