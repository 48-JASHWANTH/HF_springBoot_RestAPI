package org.hartford.springbootdemo.service;

import org.hartford.springbootdemo.dao.FlightDao;
import org.hartford.springbootdemo.entity.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceImpl implements FlightService{

    @Autowired
    private FlightDao flightDao;

//    public FlightServiceImpl(FlightDao flightDao) {
//        this.flightDao = flightDao;
//    }

    @Override
    public Flight save(Flight flight) {
        return flightDao.save(flight);
    }

    @Override
    public boolean deleteById(int id) {
        return flightDao.deleteById(id);
    }

    @Override
    public List<Flight> findAll() {
        return flightDao.findAll();
    }

    @Override
    public Flight findById(int id) {
        return flightDao.findById(id);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        return flightDao.findBySourceAndDestinationAndDepartureDate(source, destination, departureDate);
    }

    @Override
    public Flight updateById(Flight flight, int id) {
        return flightDao.updateById(flight, id);
    }
}
