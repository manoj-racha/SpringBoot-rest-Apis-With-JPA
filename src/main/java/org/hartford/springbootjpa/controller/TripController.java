package org.hartford.springbootjpa.controller;

import org.hartford.springbootjpa.model.Trip;
import org.hartford.springbootjpa.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@ResponseBody
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private TripService tripService;


    @PostMapping
    public Trip save(@RequestBody Trip trip){
        return tripService.save(trip);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeTrip(@PathVariable Long id)
    {
        Boolean result = tripService.deleteById(id);
        if(result)
            return ResponseEntity.ok().build();
        else
            return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<Trip> findAll(){
        return tripService.findAll();
    }

    @GetMapping("/{id}")
    public Trip findById(@PathVariable Long id)
    {
        return tripService.findById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trip> updateTrip(@PathVariable Long id, @RequestBody Trip trip)
    {
        Trip t = tripService.updateById(id,trip);
        if(t!=null)
            return ResponseEntity.ok().body(t);
        else
            return ResponseEntity.notFound().build();
    }
}
