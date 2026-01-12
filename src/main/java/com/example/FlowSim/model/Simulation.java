package com.example.FlowSim.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Simulation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int arrival_rate;
    private int green_time;
    private int red_time;
    private int simulationDuration;
    private int vehicles_Arrived;
    private int vehicles_passed;
    private double average_waiting_time;
    private int max_queue_length;

    public Simulation(){

    }

    public Simulation(Long id, int arrival_rate, int green_time, int red_time, int simulationDuration, int vehicles_Arrived, int vehicles_passed, double average_waiting_time, int max_queue_length) {
        this.id = id;
        this.arrival_rate = arrival_rate;
        this.green_time = green_time;
        this.red_time = red_time;
        this.simulationDuration = simulationDuration;
        this.vehicles_Arrived = vehicles_Arrived;
        this.vehicles_passed = vehicles_passed;
        this.average_waiting_time = average_waiting_time;
        this.max_queue_length = max_queue_length;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getArrival_rate() {
        return arrival_rate;
    }

    public void setArrival_rate(int arrival_rate) {
        this.arrival_rate = arrival_rate;
    }

    public int getGreen_time() {
        return green_time;
    }

    public void setGreen_time(int green_time) {
        this.green_time = green_time;
    }

    public int getRed_time() {
        return red_time;
    }

    public void setRed_time(int red_time) {
        this.red_time = red_time;
    }

    public int getSimulationDuration() {
        return simulationDuration;
    }

    public void setSimulationDuration(int simulationDuration) {
        this.simulationDuration = simulationDuration;
    }

    public int getVehicles_Arrived() {
        return vehicles_Arrived;
    }

    public void setVehicles_Arrived(int vehicles_Arrived) {
        this.vehicles_Arrived = vehicles_Arrived;
    }

    public int getVehicles_passed() {
        return vehicles_passed;
    }

    public void setVehicles_passed(int vehicles_passed) {
        this.vehicles_passed = vehicles_passed;
    }

    public double getAverage_waiting_time() {
        return average_waiting_time;
    }

    public void setAverage_waiting_time(double average_waiting_time) {
        this.average_waiting_time = average_waiting_time;
    }

    public int getMax_queue_length() {
        return max_queue_length;
    }

    public void setMax_queue_length(int max_queue_length) {
        this.max_queue_length = max_queue_length;
    }
}
