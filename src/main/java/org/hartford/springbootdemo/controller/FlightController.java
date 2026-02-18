package org.hartford.springbootdemo.controller;

import org.hartford.springbootdemo.entity.Flight;
import org.hartford.springbootdemo.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    FlightService flightService;

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight){
        return flightService.save(flight);
    }

    @DeleteMapping("/{id}")
    public boolean removeFlight(@PathVariable int id){
        return flightService.deleteById(id);
    }

    @GetMapping
    public List<Flight> getAllFlights(){
        return flightService.findAll();
    }

    @GetMapping("/{id}")
    public Flight getFlight(@PathVariable int id){
        return flightService.findById(id);
    }

    @GetMapping(value="/{source}/{destination}/{departureDate}")
    public List<Flight> getFlightsSrcDestDepart(@PathVariable String source, @PathVariable String destination, @PathVariable String departureDate){
        return flightService.findBySourceAndDestinationAndDepartureDate(source, destination, departureDate);
    }

    @PutMapping(value="/{id}")
    public Flight update(@RequestBody Flight flight,@PathVariable int id){
        return flightService.updateById(flight,id);
    }
}
