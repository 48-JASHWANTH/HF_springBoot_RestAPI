package org.hartford.springbootdemo.dao;

import org.hartford.springbootdemo.entity.Flight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


@Component
public class FlightDaoImpl implements FlightDao{
    List<Flight> flights = new ArrayList<>();
    @Override
    public Flight save(Flight flight) {
        flights.add(flight);
        return flight;
    }

    @Override
    public boolean deleteById(int id) {
        Iterator<Flight> it = flights.iterator();
        while(it.hasNext()){
            Flight f = it.next();
            if(f.getId() == id){
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Flight> findAll() {
        return flights;
    }

    @Override
    public Flight findById(int id) {
        return flights.stream().filter((f)->f.getId() == id).toList().get(0);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        return flights.stream()
                .filter((f)->f.getSource().equalsIgnoreCase(source))
                .filter((f)->f.getDestination().equalsIgnoreCase(destination))
                .filter((f)->f.getDepartureDate().equalsIgnoreCase(departureDate))
                .toList();
    }

    @Override
    public Flight updateById(Flight flight, int id) {
        for (Flight f : flights) {
            if (f.getId() == id) {
                f.setSource(flight.getSource());
                f.setDestination(flight.getDestination());
                f.setDepartureTime(flight.getDepartureTime());
                f.setDepartureDate(flight.getDepartureDate());
                return f;
            }
        }
        return null;
    }
}