package com.example.FlowSim.service;


import com.example.FlowSim.model.Simulation;
import com.example.FlowSim.repository.SimulationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SimulationService {
    @Autowired
    private SimulationRepository simulation_repository;

    public List<Simulation> getdata() {
        return simulation_repository.findAll();
    }

    public Simulation adddata(Simulation simulation) {
        return simulation_repository.save(simulation);
    }

    public String deletedata(Long id) {

        if(!simulation_repository.existsById(id)){
            return "ID not found";
        }
        simulation_repository.deleteById(id);
        return "Deleting  Successful";
    }

    public Simulation updatedata(Simulation simulation, Long id) {

        Optional<Simulation> s = simulation_repository.findById(id);

        if (s.isPresent()) {

            Simulation simulation1 = s.get();

            simulation1.setArrival_rate(simulation.getArrival_rate());
            simulation1.setGreen_time(simulation.getGreen_time());
            simulation1.setRed_time(simulation.getRed_time());
            simulation1.setSimulationDuration(simulation.getSimulationDuration());
            simulation1.setVehicles_Arrived(simulation.getVehicles_Arrived());
            simulation1.setVehicles_passed(simulation.getVehicles_passed());
            simulation1.setAverage_waiting_time(simulation.getAverage_waiting_time());
            simulation1.setMax_queue_length(simulation.getMax_queue_length());
            return simulation_repository.save(simulation1);
        }

        return null;
    }

    public Optional<Simulation> getiddata(Long id) {
        return simulation_repository.findById(id);
    }
}
