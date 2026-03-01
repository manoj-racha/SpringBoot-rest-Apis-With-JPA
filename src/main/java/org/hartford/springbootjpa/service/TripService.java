package org.hartford.springbootjpa.service;

import org.hartford.springbootjpa.model.Trip;
import org.hartford.springbootjpa.repo.TripRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripService {
    TripRepo tripRepo;

    public TripService(TripRepo tripRepo) {
        this.tripRepo = tripRepo;
    }

    public Trip save(Trip trip){

        return tripRepo.save(trip);
    }

    public List<Trip> findAll(){
        return tripRepo.findAll();
    }

    public Trip findById(Long Id)
    {
        return tripRepo.findById(Id).orElse(null);
    }

    public boolean deleteById(Long Id)
    {
        if(tripRepo.existsById(Id)) {
            tripRepo.deleteById(Id);
            return true;
        }
        else return false;
    }

    public Trip updateById(Long id, Trip trip)
    {
        Trip t = tripRepo.findById(id).orElse(null);
        if(t != null)
        {

            t.setDestination(trip.getDestination());
            t.setBudget(trip.getBudget());
            t.setStatus(trip.getStatus());
            t.setTravelStartDate(trip.getTravelStartDate());
            t.setTravelEndDate(trip.getTravelEndDate());
            t.setTravelType(trip.getTravelType());

            return tripRepo.save(t);

        }
        return null;
    }
}
