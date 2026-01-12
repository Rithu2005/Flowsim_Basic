package com.example.FlowSim.controller;


import com.example.FlowSim.model.Simulation;
import com.example.FlowSim.service.SimulationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class SimulationController {
    @Autowired
    private SimulationService simulation_service;

    @GetMapping("/flowsim/get")
    public List<Simulation> getdata(){
        return simulation_service.getdata();
    }

    @PostMapping("/flowsim/post")
    public Simulation adddata(@RequestBody Simulation simulation){
        return simulation_service.adddata(simulation);
    }

    @DeleteMapping("/flowsim/delete/{id}")
    public String deletedata(@PathVariable Long id){
        return simulation_service.deletedata(id);
    }

    @PutMapping("/flowsim/put/{id}")
    public Simulation updatedata(@RequestBody Simulation simulation,@PathVariable Long id){
        return simulation_service.updatedata(simulation,id);
    }

    @GetMapping("/flowsim/get/{id}")
    public Optional<Simulation> getiddata(@PathVariable Long id){
        return simulation_service.getiddata(id);
    }
}
